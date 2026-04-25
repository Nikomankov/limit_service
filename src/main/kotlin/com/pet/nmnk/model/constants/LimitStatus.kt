package com.pet.nmnk.model.constants

/**
 * Limit statuses
 *  - ACTIVE - active, used limit
 *  - INACTIVE - not activated limit, can be activating by transaction
 *  - BLOCKED - blocked by someone
 *  - REMOVED - removed by update or rollback request
 *  - FINISHED - the time of action has ended
 */
enum class LimitStatus {
    ACTIVE,
    INACTIVE,
    BLOCKED,
    REMOVED,
    FINISHED
}