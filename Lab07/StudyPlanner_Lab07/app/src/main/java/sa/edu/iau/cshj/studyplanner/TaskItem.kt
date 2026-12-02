package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val checkboxDescription = stringResource(
        if (task.isDone) R.string.mark_incomplete else R.string.mark_done,
        task.title
    )
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .clickable { onTaskClick(task.id) }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { checked -> onDoneChange(task.id, checked) },
            modifier = Modifier.semantics { contentDescription = checkboxDescription }
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = task.title, style = MaterialTheme.typography.titleMedium)
            Text(text = task.course, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(name = "TaskItem — not done", showBackground = true, widthDp = 360)
@Composable
private fun TaskItemNotDonePreview() {
    MaterialTheme {
        Surface {
            TaskItem(
                task = sampleTasks.first(),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}

@Preview(name = "TaskItem — done", showBackground = true, widthDp = 360)
@Composable
private fun TaskItemDonePreview() {
    MaterialTheme {
        Surface {
            TaskItem(
                task = sampleTasks.first().copy(isDone = true),
                onTaskClick = {},
                onDoneChange = { _, _ -> }
            )
        }
    }
}
