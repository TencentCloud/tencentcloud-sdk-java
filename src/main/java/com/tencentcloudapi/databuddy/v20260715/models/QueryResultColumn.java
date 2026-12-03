/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QueryResultColumn extends AbstractModel {

    /**
    * 字段名称
    */
    @SerializedName("ColumnName")
    @Expose
    private String ColumnName;

    /**
    * 字段类型
    */
    @SerializedName("ColumnType")
    @Expose
    private String ColumnType;

    /**
    * 字段注释（可选）
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
     * Get 字段名称 
     * @return ColumnName 字段名称
     */
    public String getColumnName() {
        return this.ColumnName;
    }

    /**
     * Set 字段名称
     * @param ColumnName 字段名称
     */
    public void setColumnName(String ColumnName) {
        this.ColumnName = ColumnName;
    }

    /**
     * Get 字段类型 
     * @return ColumnType 字段类型
     */
    public String getColumnType() {
        return this.ColumnType;
    }

    /**
     * Set 字段类型
     * @param ColumnType 字段类型
     */
    public void setColumnType(String ColumnType) {
        this.ColumnType = ColumnType;
    }

    /**
     * Get 字段注释（可选） 
     * @return Comment 字段注释（可选）
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set 字段注释（可选）
     * @param Comment 字段注释（可选）
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    public QueryResultColumn() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryResultColumn(QueryResultColumn source) {
        if (source.ColumnName != null) {
            this.ColumnName = new String(source.ColumnName);
        }
        if (source.ColumnType != null) {
            this.ColumnType = new String(source.ColumnType);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ColumnName", this.ColumnName);
        this.setParamSimple(map, prefix + "ColumnType", this.ColumnType);
        this.setParamSimple(map, prefix + "Comment", this.Comment);

    }
}

