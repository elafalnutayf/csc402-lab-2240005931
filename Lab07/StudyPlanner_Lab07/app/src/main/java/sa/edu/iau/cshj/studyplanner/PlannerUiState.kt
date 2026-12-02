package sa.edu.iau.cshj.studyplanner

data class PlannerUiState(
    val tasks: List<StudyTask> = emptyList()
) {
    val doneCount: Int
        get() = tasks.count { it.isDone }

    val totalCount: Int
        get() = tasks.size
}
