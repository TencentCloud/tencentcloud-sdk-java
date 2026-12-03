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

public class DeleteTagsRequest extends AbstractModel {

    /**
    * 工作空间ID（必填）
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * 要删除的标签ID列表（必填）；来源：ListTags 返回的 Items[].TagId
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
     * Get 工作空间ID（必填） 
     * @return WorkspaceId 工作空间ID（必填）
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set 工作空间ID（必填）
     * @param WorkspaceId 工作空间ID（必填）
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get 要删除的标签ID列表（必填）；来源：ListTags 返回的 Items[].TagId 
     * @return TagIds 要删除的标签ID列表（必填）；来源：ListTags 返回的 Items[].TagId
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set 要删除的标签ID列表（必填）；来源：ListTags 返回的 Items[].TagId
     * @param TagIds 要删除的标签ID列表（必填）；来源：ListTags 返回的 Items[].TagId
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    public DeleteTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteTagsRequest(DeleteTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);

    }
}

