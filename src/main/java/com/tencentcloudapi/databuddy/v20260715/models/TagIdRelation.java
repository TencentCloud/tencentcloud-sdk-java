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

public class TagIdRelation extends AbstractModel {

    /**
    * 创建的标签ID
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 该标签下创建的标签值ID列表
    */
    @SerializedName("TagValueIds")
    @Expose
    private String [] TagValueIds;

    /**
     * Get 创建的标签ID 
     * @return TagId 创建的标签ID
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 创建的标签ID
     * @param TagId 创建的标签ID
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 该标签下创建的标签值ID列表 
     * @return TagValueIds 该标签下创建的标签值ID列表
     */
    public String [] getTagValueIds() {
        return this.TagValueIds;
    }

    /**
     * Set 该标签下创建的标签值ID列表
     * @param TagValueIds 该标签下创建的标签值ID列表
     */
    public void setTagValueIds(String [] TagValueIds) {
        this.TagValueIds = TagValueIds;
    }

    public TagIdRelation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagIdRelation(TagIdRelation source) {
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

