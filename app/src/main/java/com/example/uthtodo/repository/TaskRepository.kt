
package com.example.uthtodo.data.repository

import com.example.uthtodo.data.model.Task

class TaskRepository {

    // Dữ liệu công việc mẫu theo giao diện UTH Todo
    private val mockTasks = listOf(

        Task(
            id = 1,
            title = "Nộp bài tập Lập trình di động",
            note = "Hoàn thành bài tập theo yêu cầu của giảng viên",
            category = "Học tập",
            date = "2026-12-11",
            time = "09:00",
            priority = "high",
            remind = true,
            done = true
        ),

        Task(
            id = 2,
            title = "Ôn chương 3 - Cấu trúc dữ liệu",
            note = "Ôn tập kiến thức chương 3",
            category = "Học tập",
            date = "2026-12-11",
            time = "14:00",
            priority = "medium",
            remind = true,
            done = false
        ),

        Task(
            id = 3,
            title = "Đi chợ mua đồ cho tuần",
            note = "Chuẩn bị đồ dùng cho tuần mới",
            category = "Cuộc sống",
            date = "2026-12-11",
            time = "17:30",
            priority = "low",
            remind = false,
            done = false
        ),

        Task(
            id = 4,
            title = "Họp nhóm đồ án",
            note = "Trao đổi tiến độ thực hiện đồ án",
            category = "Học tập",
            date = "2026-12-11",
            time = "20:00",
            priority = "high",
            remind = true,
            done = false
        ),

        Task(
            id = 5,
            title = "Tập thể dục 30 phút",
            note = "Duy trì thói quen vận động",
            category = "Cuộc sống",
            date = "2026-12-11",
            time = "06:30",
            priority = "medium",
            remind = true,
            done = true
        ),

        Task(
            id = 6,
            title = "Đọc 20 trang sách",
            note = "Đọc sách trước khi đi ngủ",
            category = "Cuộc sống",
            date = "2026-12-11",
            time = "21:00",
            priority = "low",
            remind = false,
            done = true
        ),

        Task(
            id = 7,
            title = "Chuẩn bị bài thuyết trình",
            note = "Hoàn thiện nội dung slide",
            category = "Học tập",
            date = "2026-12-11",
            time = "22:00",
            priority = "high",
            remind = true,
            done = false
        )
    )

    // Lấy toàn bộ danh sách công việc
    fun getTasks(): List<Task> {
        return mockTasks
    }
}
