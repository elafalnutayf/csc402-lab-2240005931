package sa.edu.iau.cshj.studyplanner

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun TaskDetailRoute(
    taskId: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val task = sampleTasks.firstOrNull { it.id == taskId }
    val chooserTitle = stringResource(R.string.share_task)

    TaskDetailScreen(
        task = task,
        onBackClick = onBackClick,
        onShareClick = {
            if (task != null) {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_text, task.title, task.course))
                }
                context.startActivity(Intent.createChooser(shareIntent, chooserTitle))
            }
        },
        modifier = modifier
    )
}

@Composable
private fun TaskDetailScreen(
    task: StudyTask?,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text(stringResource(R.string.back))
        }
        Text(
            text = stringResource(R.string.task_details),
            style = MaterialTheme.typography.headlineMedium
        )
        if (task == null) {
            Text(stringResource(R.string.task_missing))
        } else {
            Text(task.title, style = MaterialTheme.typography.titleLarge)
            Text(task.course, style = MaterialTheme.typography.bodyLarge)
            Button(onClick = onShareClick) {
                Text(stringResource(R.string.share_task))
            }
        }
    }
}
