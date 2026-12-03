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

public class GetAssetTagsRequest extends AbstractModel {

    /**
    * <p>工作空间ID（必填）</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>批量查询项列表（必填），每项指定资产类型和资产ID</p>
    */
    @SerializedName("QueryItems")
    @Expose
    private AssetItem [] QueryItems;

    /**
     * Get <p>工作空间ID（必填）</p> 
     * @return WorkspaceId <p>工作空间ID（必填）</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>工作空间ID（必填）</p>
     * @param WorkspaceId <p>工作空间ID（必填）</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>批量查询项列表（必填），每项指定资产类型和资产ID</p> 
     * @return QueryItems <p>批量查询项列表（必填），每项指定资产类型和资产ID</p>
     */
    public AssetItem [] getQueryItems() {
        return this.QueryItems;
    }

    /**
     * Set <p>批量查询项列表（必填），每项指定资产类型和资产ID</p>
     * @param QueryItems <p>批量查询项列表（必填），每项指定资产类型和资产ID</p>
     */
    public void setQueryItems(AssetItem [] QueryItems) {
        this.QueryItems = QueryItems;
    }

    public GetAssetTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetAssetTagsRequest(GetAssetTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.QueryItems != null) {
            this.QueryItems = new AssetItem[source.QueryItems.length];
            for (int i = 0; i < source.QueryItems.length; i++) {
                this.QueryItems[i] = new AssetItem(source.QueryItems[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArrayObj(map, prefix + "QueryItems.", this.QueryItems);

    }
}

