
package com.example.uthtodo.data.remote

import com.example.uthtodo.data.model.Subtask
import com.example.uthtodo.data.model.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

class TaskApiService(
    private val baseUrl: String,
    private val token: String
) {
    private val client = OkHttpClient()

    suspend fun getTasks(): List<Task> = withContext(Dispatchers.IO) {

        val url = "${baseUrl.trimEnd('/')}/mock/teach/tasks"

        val request = Request.Builder()
            .url(url)
            .get()
            .addHeader("Authorization", "Bearer $token")
            .addHeader("Accept", "application/json")
            .build()

        client.newCall(request).execute().use { response ->

            if (!response.isSuccessful) {
                throw IOException(
                    "Lỗi API: HTTP ${response.code}"
                )
            }

            val responseBody = response.body?.string()
                ?: throw IOException("API không trả về dữ liệu")

            parseTasks(responseBody)
        }
    }

    private fun parseTasks(json: String): List<Task> {

        val root = json.trim()

        val taskArray = when {
            root.startsWith("[") -> JSONArray(root)

            root.startsWith("{") -> {
                val obj = JSONObject(root)

                when {
                    obj.has("tasks") ->
                        obj.getJSONArray("tasks")

                    obj.has("data") &&
                            obj.get("data") is JSONArray ->
                        obj.getJSONArray("data")

                    else -> throw IOException(
                        "Không tìm thấy danh sách tasks trong JSON"
                    )
                }
            }

            else -> throw IOException("JSON API không hợp lệ")
        }

        return List(taskArray.length()) { index ->

            val item = taskArray.getJSONObject(index)

            val subtasksJson = item.optJSONArray("subtasks")
                ?: JSONArray()

            val subtasks = List(subtasksJson.length()) { subIndex ->
                val subtask = subtasksJson.getJSONObject(subIndex)

                Subtask(
                    id = subtask.optInt("id"),
                    title = subtask.optString("title"),
                    done = subtask.optBoolean("done")
                )
            }

            Task(
                id = item.optInt("id"),
                title = item.optString("title"),
                note = item.optString("note"),
                category = item.optString("category"),
                date = item.optString("date"),
                time = item.optString("time"),
                priority = item.optString("priority"),
                remind = item.optBoolean("remind"),
                done = item.optBoolean("done"),
                subtasks = subtasks
            )
        }
    }
}
