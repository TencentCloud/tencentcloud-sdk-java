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

public class AssetFieldTagInfo extends AbstractModel {

    /**
    * 标签ID；特殊值：-1表示清除标记，服务端清除该FieldName下所有字段标签
    */
    @SerializedName("TagId")
    @Expose
    private Long TagId;

    /**
    * 标签名称
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * 字段名称
    */
    @SerializedName("FieldName")
    @Expose
    private String FieldName;

    /**
    * 字段类型，如string、int等
    */
    @SerializedName("FieldType")
    @Expose
    private String FieldType;

    /**
    * 标签值ID；属性标签可为0
    */
    @SerializedName("TagValueId")
    @Expose
    private Long TagValueId;

    /**
    * 标签值；非脱敏标签必填
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
     * Get 标签ID；特殊值：-1表示清除标记，服务端清除该FieldName下所有字段标签 
     * @return TagId 标签ID；特殊值：-1表示清除标记，服务端清除该FieldName下所有字段标签
     */
    public Long getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签ID；特殊值：-1表示清除标记，服务端清除该FieldName下所有字段标签
     * @param TagId 标签ID；特殊值：-1表示清除标记，服务端清除该FieldName下所有字段标签
     */
    public void setTagId(Long TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 标签名称 
     * @return TagName 标签名称
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set 标签名称
     * @param TagName 标签名称
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签 
     * @return Type 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签
     * @param Type 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get 字段名称 
     * @return FieldName 字段名称
     */
    public String getFieldName() {
        return this.FieldName;
    }

    /**
     * Set 字段名称
     * @param FieldName 字段名称
     */
    public void setFieldName(String FieldName) {
        this.FieldName = FieldName;
    }

    /**
     * Get 字段类型，如string、int等 
     * @return FieldType 字段类型，如string、int等
     */
    public String getFieldType() {
        return this.FieldType;
    }

    /**
     * Set 字段类型，如string、int等
     * @param FieldType 字段类型，如string、int等
     */
    public void setFieldType(String FieldType) {
        this.FieldType = FieldType;
    }

    /**
     * Get 标签值ID；属性标签可为0 
     * @return TagValueId 标签值ID；属性标签可为0
     */
    public Long getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set 标签值ID；属性标签可为0
     * @param TagValueId 标签值ID；属性标签可为0
     */
    public void setTagValueId(Long TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get 标签值；非脱敏标签必填 
     * @return TagValue 标签值；非脱敏标签必填
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值；非脱敏标签必填
     * @param TagValue 标签值；非脱敏标签必填
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    public AssetFieldTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetFieldTagInfo(AssetFieldTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new Long(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.FieldName != null) {
            this.FieldName = new String(source.FieldName);
        }
        if (source.FieldType != null) {
            this.FieldType = new String(source.FieldType);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new Long(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "FieldName", this.FieldName);
        this.setParamSimple(map, prefix + "FieldType", this.FieldType);
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);

    }
}

