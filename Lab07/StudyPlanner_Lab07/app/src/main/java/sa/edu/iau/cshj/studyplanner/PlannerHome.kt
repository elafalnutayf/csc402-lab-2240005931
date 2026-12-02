package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

internal val sampleTasks = listOf(
    StudyTask(1, "Review Compose", "CSC 402"),
    StudyTask(2, "Practice Kotlin", "CSC 402"),
    StudyTask(3, "Read image filtering notes", "Image Processing"),
    StudyTask(4, "Update the prototype", "Human–Computer Interaction"),
    StudyTask(5, "Review research papers", "Graduation Proposal")
)

private val taskListSaver = listSaver<List<StudyTask>, Int>(
    save = { tasks -> tasks.filter { it.isDone }.map { it.id } },
    restore = { doneIds ->
        sampleTasks.map { task -> task.copy(isDone = task.id in doneIds) }
    }
)

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var tasks by rememberSaveable(stateSaver = taskListSaver) { mutableStateOf(sampleTasks) }

    PlannerHomeScreen(
        uiState = PlannerUiState(tasks = tasks),
        onTaskClick = onTaskClick,
        onDoneChange = { taskId, isDone ->
            tasks = tasks.map { task ->
                if (task.id == taskId) task.copy(isDone = isDone) else task
            }
        },
        modifier = modifier
    )
}

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.greeting),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = stringResource(R.string.progress, uiState.doneCount, uiState.totalCount),
            style = MaterialTheme.typography.bodyLarge
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }
    }
}

@Preview(name = "Planner Home — five tasks", showBackground = true, widthDp = 360, heightDp = 480)
@Composable
private fun PlannerHomePreview() {
    MaterialTheme {
        Surface {
            PlannerHomeScreen(
                uiState = PlannerUiState(tasks = sampleTasks),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}
