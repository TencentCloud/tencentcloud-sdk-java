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

public class TagValueQueryItem extends AbstractModel {

    /**
    * 标签ID（必填）；来源：ListTags 返回的 Items[].TagId
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 该标签下要查询的标签值ID列表（可选，不传则返回 TagValues 为空列表）；来源：ListTags 返回的 Items[].TagValues[].TagValueId
    */
    @SerializedName("TagValueIds")
    @Expose
    private String [] TagValueIds;

    /**
     * Get 标签ID（必填）；来源：ListTags 返回的 Items[].TagId 
     * @return TagId 标签ID（必填）；来源：ListTags 返回的 Items[].TagId
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签ID（必填）；来源：ListTags 返回的 Items[].TagId
     * @param TagId 标签ID（必填）；来源：ListTags 返回的 Items[].TagId
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 该标签下要查询的标签值ID列表（可选，不传则返回 TagValues 为空列表）；来源：ListTags 返回的 Items[].TagValues[].TagValueId 
     * @return TagValueIds 该标签下要查询的标签值ID列表（可选，不传则返回 TagValues 为空列表）；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public String [] getTagValueIds() {
        return this.TagValueIds;
    }

    /**
     * Set 该标签下要查询的标签值ID列表（可选，不传则返回 TagValues 为空列表）；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     * @param TagValueIds 该标签下要查询的标签值ID列表（可选，不传则返回 TagValues 为空列表）；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public void setTagValueIds(String [] TagValueIds) {
        this.TagValueIds = TagValueIds;
    }

    public TagValueQueryItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueQueryItem(TagValueQueryItem source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagValueIds != null) {
            this.TagValueIds = new String[source.TagValueIds.length];
            for (int i = 0; i < source.TagValueIds.length; i++) {
                this.TagValueIds[i] = new String(source.TagValueIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamArraySimple(map, prefix + "TagValueIds.", this.TagValueIds);

    }
}

