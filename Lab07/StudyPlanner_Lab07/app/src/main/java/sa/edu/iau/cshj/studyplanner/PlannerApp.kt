package sa.edu.iau.cshj.studyplanner

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
private object PlannerHome

@Serializable
private data class TaskDetails(val taskId: Int)

@Composable
fun PlannerApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome,
        modifier = modifier
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { taskId -> navController.navigate(TaskDetails(taskId)) }
            )
        }

        composable<TaskDetails> { entry ->
            TaskDetailRoute(
                taskId = entry.toRoute<TaskDetails>().taskId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
