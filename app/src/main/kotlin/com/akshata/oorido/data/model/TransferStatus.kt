package com.akshata.oorido.data.model

import java.time.LocalDateTime

data class TransferStatus(
    val id: Int,
    val stages: List<Stage>
)

data class Stage(
    val id: Int,
    val name: String,
    val status: StageStatus,
    val timestamp: LocalDateTime,
    val description: String?,
    val isActionable: Boolean = false,
    val actionText: String? = null,
    val subtext: String? = null
)

enum class StageStatus {
    COMPLETED,
    CURRENT,
    PENDING,
    SUBMITTED
}
