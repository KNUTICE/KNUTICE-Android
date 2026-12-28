package com.doyoonkim.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class NoticeEntity(
    @PrimaryKey(autoGenerate = true) val noticeEntityId: Int = 0,
    @ColumnInfo("ntt_id") val nttId: Int = -1,
    @ColumnInfo("notice_title") val title: String,
    @ColumnInfo("notice_url") val url: String,
    @ColumnInfo("notice_image") val imageUrl: String,
    @ColumnInfo("info_dept") val departName: String,

    @ColumnInfo("dept_code", defaultValue = "-1") val departmentCode: Int,
    @ColumnInfo("info_timestamp") val timestamp: String,
    @Deprecated("String-type Topic ID has been migrated to Int-type ID")
    @ColumnInfo("notice_category") val noticeCategory: String
) {
    val hasDepartmentCode: Boolean
        get() = this.departmentCode >= 0
}
