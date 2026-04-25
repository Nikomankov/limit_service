package com.pet.nmnk.model.constants

/**
 * When time of activity limit ended we need to choose what to do with him.
 *  - NO - mark as FINISHED
 *  - YES - reset counters and started again
 */
enum class RestoreAction {
    NO,
    YES,
    //TODO: thing about another actions
}