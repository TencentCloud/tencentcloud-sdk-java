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

public class AttachAssetTagItem extends AbstractModel {

    /**
    * 资产类型（必填），如 TABLE、VIEW 等；来源：SearchAsset 返回的 Items[].AssetType
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * 资产全局ID（必填）；来源：SearchAsset 返回的 Items[].AssetGuid
    */
    @SerializedName("AssetGuid")
    @Expose
    private String AssetGuid;

    /**
    * 资产级标签列表（可选），单个资产上限50个
    */
    @SerializedName("Tags")
    @Expose
    private AttachTagInfo [] Tags;

    /**
    * 字段级标签列表（可选），TagId=-1时视为清除标记
    */
    @SerializedName("FieldTags")
    @Expose
    private AssetFieldTagInfo [] FieldTags;

    /**
     * Get 资产类型（必填），如 TABLE、VIEW 等；来源：SearchAsset 返回的 Items[].AssetType 
     * @return AssetType 资产类型（必填），如 TABLE、VIEW 等；来源：SearchAsset 返回的 Items[].AssetType
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set 资产类型（必填），如 TABLE、VIEW 等；来源：SearchAsset 返回的 Items[].AssetType
     * @param AssetType 资产类型（必填），如 TABLE、VIEW 等；来源：SearchAsset 返回的 Items[].AssetType
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get 资产全局ID（必填）；来源：SearchAsset 返回的 Items[].AssetGuid 
     * @return AssetGuid 资产全局ID（必填）；来源：SearchAsset 返回的 Items[].AssetGuid
     */
    public String getAssetGuid() {
        return this.AssetGuid;
    }

    /**
     * Set 资产全局ID（必填）；来源：SearchAsset 返回的 Items[].AssetGuid
     * @param AssetGuid 资产全局ID（必填）；来源：SearchAsset 返回的 Items[].AssetGuid
     */
    public void setAssetGuid(String AssetGuid) {
        this.AssetGuid = AssetGuid;
    }

    /**
     * Get 资产级标签列表（可选），单个资产上限50个 
     * @return Tags 资产级标签列表（可选），单个资产上限50个
     */
    public AttachTagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set 资产级标签列表（可选），单个资产上限50个
     * @param Tags 资产级标签列表（可选），单个资产上限50个
     */
    public void setTags(AttachTagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 字段级标签列表（可选），TagId=-1时视为清除标记 
     * @return FieldTags 字段级标签列表（可选），TagId=-1时视为清除标记
     */
    public AssetFieldTagInfo [] getFieldTags() {
        return this.FieldTags;
    }

    /**
     * Set 字段级标签列表（可选），TagId=-1时视为清除标记
     * @param FieldTags 字段级标签列表（可选），TagId=-1时视为清除标记
     */
    public void setFieldTags(AssetFieldTagInfo [] FieldTags) {
        this.FieldTags = FieldTags;
    }

    public AttachAssetTagItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AttachAssetTagItem(AttachAssetTagItem source) {
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetGuid != null) {
            this.AssetGuid = new String(source.AssetGuid);
        }
        if (source.Tags != null) {
            this.Tags = new AttachTagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new AttachTagInfo(source.Tags[i]);
            }
        }
        if (source.FieldTags != null) {
            this.FieldTags = new AssetFieldTagInfo[source.FieldTags.length];
            for (int i = 0; i < source.FieldTags.length; i++) {
                this.FieldTags[i] = new AssetFieldTagInfo(source.FieldTags[i]);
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
        this.setParamArrayObj(map, prefix + "FieldTags.", this.FieldTags);

    }
}

