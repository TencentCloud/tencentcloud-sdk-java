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

public class CreateTagValueInfo extends AbstractModel {

    /**
    * 标签值内容（必填）
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * 标签值权重（可选，正整数，默认为 1）；值越小排序越靠前；不传或传入小于等于 0 的值时自动取默认值 1
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
     * Get 标签值内容（必填） 
     * @return TagValue 标签值内容（必填）
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值内容（必填）
     * @param TagValue 标签值内容（必填）
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get 标签值权重（可选，正整数，默认为 1）；值越小排序越靠前；不传或传入小于等于 0 的值时自动取默认值 1 
     * @return Weight 标签值权重（可选，正整数，默认为 1）；值越小排序越靠前；不传或传入小于等于 0 的值时自动取默认值 1
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set 标签值权重（可选，正整数，默认为 1）；值越小排序越靠前；不传或传入小于等于 0 的值时自动取默认值 1
     * @param Weight 标签值权重（可选，正整数，默认为 1）；值越小排序越靠前；不传或传入小于等于 0 的值时自动取默认值 1
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    public CreateTagValueInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagValueInfo(CreateTagValueInfo source) {
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);

    }
}

