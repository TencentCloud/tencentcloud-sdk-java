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

public class AssetTagsResult extends AbstractModel {

    /**
    * 资产类型；对应 SearchAsset 返回的 Items[].AssetType
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * 资产全局ID；对应 SearchAsset 返回的 Items[].AssetGuid
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * 该资产上挂载的资产级标签列表
    */
    @SerializedName("Tags")
    @Expose
    private AssetTagInfo [] Tags;

    /**
     * Get 资产类型；对应 SearchAsset 返回的 Items[].AssetType 
     * @return AssetType 资产类型；对应 SearchAsset 返回的 Items[].AssetType
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set 资产类型；对应 SearchAsset 返回的 Items[].AssetType
     * @param AssetType 资产类型；对应 SearchAsset 返回的 Items[].AssetType
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get 资产全局ID；对应 SearchAsset 返回的 Items[].AssetGuid 
     * @return AssetGuid 资产全局ID；对应 SearchAsset 返回的 Items[].AssetGuid
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set 资产全局ID；对应 SearchAsset 返回的 Items[].AssetGuid
     * @param AssetGuid 资产全局ID；对应 SearchAsset 返回的 Items[].AssetGuid
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get 该资产上挂载的资产级标签列表 
     * @return Tags 该资产上挂载的资产级标签列表
     */
    public AssetTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set 该资产上挂载的资产级标签列表
     * @param Tags 该资产上挂载的资产级标签列表
     */
    public void setTags(AssetTagInfo [] Tags) {
        this.Tags = Tags;
    }

    public AssetTagsResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AssetTagsResult(AssetTagsResult source) {
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.Tags != null) {
            this.Tags = new AssetTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AssetTagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamSimple(map, prefix + "AssetGuid", this.AssetGuid);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

