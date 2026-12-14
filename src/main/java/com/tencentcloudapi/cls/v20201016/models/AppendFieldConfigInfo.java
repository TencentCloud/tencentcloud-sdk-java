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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AppendFieldConfigInfo extends AbstractModel {

    /**
    * <p>系统来源字段，系统自动获取对应值。可选值：uin、region、topic_id、logset_id</p>
    */
    @SerializedName("SourceFields")
    @Expose
    private String [] SourceFields;

    /**
    * <p>自定义字段键值对。</p><p>入参限制：最多可以创建5个自定义字段键值对；自定义字段名非空、同一任务内不重复、不得与已选来源字段 Key 重复。</p>
    */
    @SerializedName("CustomFields")
    @Expose
    private CustomField [] CustomFields;

    /**
     * Get <p>系统来源字段，系统自动获取对应值。可选值：uin、region、topic_id、logset_id</p> 
     * @return SourceFields <p>系统来源字段，系统自动获取对应值。可选值：uin、region、topic_id、logset_id</p>
     */
    public String [] getSourceFields() {
        return this.SourceFields;
    }

    /**
     * Set <p>系统来源字段，系统自动获取对应值。可选值：uin、region、topic_id、logset_id</p>
     * @param SourceFields <p>系统来源字段，系统自动获取对应值。可选值：uin、region、topic_id、logset_id</p>
     */
    public void setSourceFields(String [] SourceFields) {
        this.SourceFields = SourceFields;
    }

    /**
     * Get <p>自定义字段键值对。</p><p>入参限制：最多可以创建5个自定义字段键值对；自定义字段名非空、同一任务内不重复、不得与已选来源字段 Key 重复。</p> 
     * @return CustomFields <p>自定义字段键值对。</p><p>入参限制：最多可以创建5个自定义字段键值对；自定义字段名非空、同一任务内不重复、不得与已选来源字段 Key 重复。</p>
     */
    public CustomField [] getCustomFields() {
        return this.CustomFields;
    }

    /**
     * Set <p>自定义字段键值对。</p><p>入参限制：最多可以创建5个自定义字段键值对；自定义字段名非空、同一任务内不重复、不得与已选来源字段 Key 重复。</p>
     * @param CustomFields <p>自定义字段键值对。</p><p>入参限制：最多可以创建5个自定义字段键值对；自定义字段名非空、同一任务内不重复、不得与已选来源字段 Key 重复。</p>
     */
    public void setCustomFields(CustomField [] CustomFields) {
        this.CustomFields = CustomFields;
    }

    public AppendFieldConfigInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AppendFieldConfigInfo(AppendFieldConfigInfo source) {
        if (source.SourceFields != null) {
            this.SourceFields = new String[source.SourceFields.length];
            for (int i = 0; i < source.SourceFields.length; i++) {
                this.SourceFields[i] = new String(source.SourceFields[i]);
            }
        }
        if (source.CustomFields != null) {
            this.CustomFields = new CustomField[source.CustomFields.length];
            for (int i = 0; i < source.CustomFields.length; i++) {
                this.CustomFields[i] = new CustomField(source.CustomFields[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SourceFields.", this.SourceFields);
        this.setParamArrayObj(map, prefix + "CustomFields.", this.CustomFields);

    }
}

