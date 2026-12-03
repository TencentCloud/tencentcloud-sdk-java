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

public class AssetTagInfo extends AbstractModel {

    /**
    * 标签ID
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 标签名称
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * 标签值ID，属性标签可为0；TagType=4时非必填
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * 标签值；TagType=4时非必填
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * 标签是否已被删除（true=已删除，前端可据此置灰展示）
    */
    @SerializedName("IsDeleted")
    @Expose
    private Boolean IsDeleted;

    /**
    * 标签类型；枚举值：1-治理标签，2-自定义标签，3-属性标签，4-脱敏标签
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
     * Get 标签ID 
     * @return TagId 标签ID
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签ID
     * @param TagId 标签ID
     */
    public void setTagId(String TagId) {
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
     * Get 标签值ID，属性标签可为0；TagType=4时非必填 
     * @return TagValueId 标签值ID，属性标签可为0；TagType=4时非必填
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set 标签值ID，属性标签可为0；TagType=4时非必填
     * @param TagValueId 标签值ID，属性标签可为0；TagType=4时非必填
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get 标签值；TagType=4时非必填 
     * @return TagValue 标签值；TagType=4时非必填
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值；TagType=4时非必填
     * @param TagValue 标签值；TagType=4时非必填
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get 标签是否已被删除（true=已删除，前端可据此置灰展示） 
     * @return IsDeleted 标签是否已被删除（true=已删除，前端可据此置灰展示）
     */
    public Boolean getIsDeleted() {
        return this.IsDeleted;
    }

    /**
     * Set 标签是否已被删除（true=已删除，前端可据此置灰展示）
     * @param IsDeleted 标签是否已被删除（true=已删除，前端可据此置灰展示）
     */
    public void setIsDeleted(Boolean IsDeleted) {
        this.IsDeleted = IsDeleted;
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

    public AssetTagInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetTagInfo(AssetTagInfo source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.IsDeleted != null) {
            this.IsDeleted = new Boolean(source.IsDeleted);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "IsDeleted", this.IsDeleted);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

