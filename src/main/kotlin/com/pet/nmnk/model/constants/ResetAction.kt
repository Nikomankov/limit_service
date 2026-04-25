package com.pet.nmnk.model.constants

/**
 * When limits was updated theirs time action can be changed by new periodType and periodLen. We need set action
 * what to do when it happens.
 *  - NOTHING - nothing to do with counters
 *  - RESET_COUNTER - reset operations count to 0
 *  - RESET_SUM - reset sum to 0
 *  - RESET_ALL - reset sum and operation count to 0
 *  - RECALCULATE - recalculate current counters ... TODO
 */
enum class ResetAction {
    NOTHING,
    RESET_COUNTER,
    RESET_SUM,
    RESET_ALL,
    RECALCULATE,
}