package com.example.core.extensions

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/**
 * Updates the state flow using a transform function.
 */
inline fun <T> MutableStateFlow<T>.updateState(
    crossinline transform: (T) -> T
) {
    update(transform)
}

/**
 * Generic extension to update a nested state object/property immutably within any StateFlow.
 *
 * @param getter Extracts the nested state from the root state.
 * @param setter Replaces the nested state in the root state.
 * @param transform Transformation block applied to the nested state.
 */
inline fun <RootState, NestedState> MutableStateFlow<RootState>.updateNested(
    crossinline getter: (RootState) -> NestedState,
    crossinline setter: (RootState, NestedState) -> RootState,
    crossinline transform: (NestedState) -> NestedState
) {
    update { currentState ->
        val nested = getter(currentState)
        val updatedNested = transform(nested)
        setter(currentState, updatedNested)
    }
}
