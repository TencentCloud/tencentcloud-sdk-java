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

public class TagInfoResult extends AbstractModel {

    /**
    * 标签ID；对应 ListTags 返回的 Items[].TagId
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 标签名称；对应 ListTags 返回的 Items[].TagName
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * 该标签下的标签值结果列表；请求时传了 TagValueIds 则仅返回对应值，未传则返回空列表
    */
    @SerializedName("TagValues")
    @Expose
    private TagValueResultItem [] TagValues;

    /**
     * Get 标签ID；对应 ListTags 返回的 Items[].TagId 
     * @return TagId 标签ID；对应 ListTags 返回的 Items[].TagId
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签ID；对应 ListTags 返回的 Items[].TagId
     * @param TagId 标签ID；对应 ListTags 返回的 Items[].TagId
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 标签名称；对应 ListTags 返回的 Items[].TagName 
     * @return TagName 标签名称；对应 ListTags 返回的 Items[].TagName
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set 标签名称；对应 ListTags 返回的 Items[].TagName
     * @param TagName 标签名称；对应 ListTags 返回的 Items[].TagName
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get 该标签下的标签值结果列表；请求时传了 TagValueIds 则仅返回对应值，未传则返回空列表 
     * @return TagValues 该标签下的标签值结果列表；请求时传了 TagValueIds 则仅返回对应值，未传则返回空列表
     */
    public TagValueResultItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set 该标签下的标签值结果列表；请求时传了 TagValueIds 则仅返回对应值，未传则返回空列表
     * @param TagValues 该标签下的标签值结果列表；请求时传了 TagValueIds 则仅返回对应值，未传则返回空列表
     */
    public void setTagValues(TagValueResultItem [] TagValues) {
        this.TagValues = TagValues;
    }

    public TagInfoResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagInfoResult(TagInfoResult source) {
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagValues != null) {
            this.TagValues = new TagValueResultItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new TagValueResultItem(source.TagValues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);

    }
}

