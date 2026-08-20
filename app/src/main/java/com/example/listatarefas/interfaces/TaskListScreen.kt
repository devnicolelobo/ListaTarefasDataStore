package com.example.listatarefas.interfaces

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.listatarefas.model.Task
import com.example.listatarefas.model.TaskPriority
import com.example.listatarefas.repository.TaskRepository
import com.example.listatarefas.util.DateValidator
import kotlinx.coroutines.launch

private val Primary = Color(0xFFD97A9A)
private val Background = Color(0xFFFFF7FA)
private val TextSecondary = Color(0xFF8B7280)
private val TextPrimary = Color(0xFF3D2C35)
private val ErrorColor = Color(0xFFC62858)
private val Outline = Color(0xFFEBC4D4)

// Tela principal com formulário de cadastro e lista de tarefas salvas.
@Composable
fun TaskListScreen(
    repository: TaskRepository,
    modifier: Modifier = Modifier,
) {
    val tasks by repository.getTasks().collectAsState(initial = emptyList())
    var dateInput by remember { mutableStateOf("") }
    var taskInput by remember { mutableStateOf("") }
    var selectedPriority by remember { mutableStateOf<TaskPriority?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Primary,
            background = Background,
            surface = Color.White,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(top = 24.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Lista de tarefas - Nicole Santos",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Primary,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        FormField(
                            value = dateInput,
                            onValueChange = {
                                dateInput = it
                                errorMessage = null
                            },
                            label = "Data",
                            placeholder = "dd/MM/aaaa",
                        )

                        FormField(
                            value = taskInput,
                            onValueChange = {
                                taskInput = it
                                errorMessage = null
                            },
                            label = "Tarefa",
                            placeholder = "Ex.: Estudar Kotlin",
                        )

                        Text(
                            text = "Prioridade",
                            fontSize = 14.sp,
                            color = TextSecondary,
                            fontWeight = FontWeight.Medium,
                        )

                        PrioritySelector(
                            selected = selectedPriority,
                            onSelect = {
                                selectedPriority = it
                                errorMessage = null
                            },
                        )

                        Button(
                            onClick = {
                                val dateError = DateValidator.validate(dateInput)
                                when {
                                    taskInput.isBlank() -> {
                                        errorMessage = "Informe a tarefa."
                                    }
                                    selectedPriority == null -> {
                                        errorMessage = "Escolha a prioridade: Alta, Média ou Baixa."
                                    }
                                    dateError != null -> {
                                        errorMessage = dateError
                                    }
                                    else -> {
                                        scope.launch {
                                            repository.addTask(
                                                Task(
                                                    description = taskInput.trim(),
                                                    date = dateInput.trim(),
                                                    priority = selectedPriority!!.label,
                                                ),
                                            )
                                            dateInput = ""
                                            taskInput = ""
                                            selectedPriority = null
                                            errorMessage = null
                                        }
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        ) {
                            Text("Adicionar tarefa", fontWeight = FontWeight.SemiBold)
                        }

                        if (errorMessage != null) {
                            Text(
                                text = errorMessage.orEmpty(),
                                color = ErrorColor,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Tarefas salvas:",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.fillMaxWidth(),
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        if (tasks.isEmpty()) {
                            Text(
                                text = "Nenhuma tarefa cadastrada ainda.",
                                color = TextSecondary,
                                fontSize = 15.sp,
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(320.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                itemsIndexed(tasks) { index, task ->
                                    TaskItemCard(
                                        index = index + 1,
                                        task = task,
                                        onDelete = {
                                            scope.launch {
                                                repository.deleteTaskAt(index)
                                            }
                                        },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrioritySelector(
    selected: TaskPriority?,
    onSelect: (TaskPriority) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TaskPriority.entries.forEach { priority ->
            PriorityChip(
                priority = priority,
                selected = selected == priority,
                onClick = { onSelect(priority) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun PriorityChip(
    priority: TaskPriority,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor = if (selected) priority.accent else Outline
    val backgroundColor = if (selected) priority.badgeBackground else Color.White

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(priority.accent),
        )
        Text(
            text = priority.label,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) priority.badgeText else TextSecondary,
        )
    }
}

@Composable
private fun TaskItemCard(
    index: Int,
    task: Task,
    onDelete: () -> Unit,
) {
    val priority = TaskPriority.fromText(task.priority) ?: TaskPriority.MEDIA

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFAFAFA))
            .border(1.dp, Outline.copy(alpha = 0.6f), RoundedCornerShape(14.dp)),
    ) {
        Box(
            modifier = Modifier
                .width(5.dp)
                .height(88.dp)
                .background(
                    priority.accent,
                    RoundedCornerShape(topStart = 14.dp, bottomStart = 14.dp),
                ),
        )

        Row(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Primary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = index.toString(),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Primary,
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.description,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.date,
                    fontSize = 13.sp,
                    color = TextSecondary,
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                PriorityBadge(priority = priority)

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(32.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "Excluir tarefa",
                        tint = TextSecondary,
                    )
                }
            }
        }
    }
}

@Composable
private fun PriorityBadge(priority: TaskPriority) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(priority.badgeBackground)
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(priority.accent),
        )
        Text(
            text = priority.label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = priority.badgeText,
        )
    }
}

@Composable
private fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Primary,
            unfocusedBorderColor = Outline,
            focusedLabelColor = Primary,
            cursorColor = Primary,
        ),
    )
}
