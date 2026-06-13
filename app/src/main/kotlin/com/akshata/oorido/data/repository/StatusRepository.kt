package com.akshata.oorido.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import com.akshata.oorido.data.model.Stage
import com.akshata.oorido.data.model.StageStatus
import com.akshata.oorido.data.model.TransferStatus
import java.time.LocalDateTime

class StatusRepository {
    
    fun getNormalTransferStatus(): Flow<TransferStatus> = flowOf(
        TransferStatus(
            id = 1,
            stages = listOf(
                Stage(
                    id = 1,
                    name = "Started",
                    status = StageStatus.COMPLETED,
                    timestamp = LocalDateTime.now(),
                    description = "Your transfer of PHP 500.00 has been submitted successfully.",
                    isActionable = false
                ),
                Stage(
                    id = 2,
                    name = "Available for pickup",
                    status = StageStatus.CURRENT,
                    timestamp = LocalDateTime.now(),
                    description = "Beneficiary can now collect PHP 500.00 from XYZ Partner location.",
                    isActionable = false
                ),
                Stage(
                    id = 3,
                    name = "Picked up",
                    status = StageStatus.PENDING,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                )
            )
        )
    )

    fun getOnHoldTransferStatus(): Flow<TransferStatus> = flowOf(
        TransferStatus(
            id = 1,
            stages = listOf(
                Stage(
                    id = 1,
                    name = "Started",
                    status = StageStatus.COMPLETED,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                ),
                Stage(
                    id = 2,
                    name = "On Hold",
                    status = StageStatus.CURRENT,
                    timestamp = LocalDateTime.now(),
                    description = "Additional details required to complete transaction.",
                    isActionable = true,
                    actionText = "Add Information",
                    subtext = "Information Required. Tap to submit additional details."
                ),
                Stage(
                    id = 3,
                    name = "Available for pickup",
                    status = StageStatus.PENDING,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                ),
                Stage(
                    id = 4,
                    name = "Picked up",
                    status = StageStatus.PENDING,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                )
            )
        )
    )

    fun getSubmittedTransferStatus(): Flow<TransferStatus> = flowOf(
        TransferStatus(
            id = 1,
            stages = listOf(
                Stage(
                    id = 1,
                    name = "Started",
                    status = StageStatus.COMPLETED,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                ),
                Stage(
                    id = 2,
                    name = "On Hold",
                    status = StageStatus.COMPLETED,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false,
                    subtext = "Information Submitted"
                ),
                Stage(
                    id = 3,
                    name = "Under Review",
                    status = StageStatus.CURRENT,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false,
                    subtext = "Subtext",
                    actionText = "Submitted"
                ),
                Stage(
                    id = 4,
                    name = "Available for pickup",
                    status = StageStatus.PENDING,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                ),
                Stage(
                    id = 5,
                    name = "Picked up",
                    status = StageStatus.PENDING,
                    timestamp = LocalDateTime.now(),
                    description = null,
                    isActionable = false
                )
            )
        )
    )
}
