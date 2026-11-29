package com.j3zich.myapp010asharedtasklist

data class Task(
	val title: String = "",
	val completed: Boolean = false,
	val deadline: Long = 0L
)
