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

public class TagValueResultItem extends AbstractModel {

    /**
    * 标签值ID；对应 ListTags 返回的 Items[].TagValues[].TagValueId
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * 标签值内容；对应 ListTags 返回的 Items[].TagValues[].TagValue
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
     * Get 标签值ID；对应 ListTags 返回的 Items[].TagValues[].TagValueId 
     * @return TagValueId 标签值ID；对应 ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set 标签值ID；对应 ListTags 返回的 Items[].TagValues[].TagValueId
     * @param TagValueId 标签值ID；对应 ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get 标签值内容；对应 ListTags 返回的 Items[].TagValues[].TagValue 
     * @return TagValue 标签值内容；对应 ListTags 返回的 Items[].TagValues[].TagValue
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值内容；对应 ListTags 返回的 Items[].TagValues[].TagValue
     * @param TagValue 标签值内容；对应 ListTags 返回的 Items[].TagValues[].TagValue
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    public TagValueResultItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagValueResultItem(TagValueResultItem source) {
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);

    }
}

