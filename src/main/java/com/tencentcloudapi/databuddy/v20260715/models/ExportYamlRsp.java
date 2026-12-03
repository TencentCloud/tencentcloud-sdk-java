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

public class ExportYamlRsp extends AbstractModel {

    /**
    * <p>YAML</p>
    */
    @SerializedName("YamlContent")
    @Expose
    private String YamlContent;

    /**
    * <p>类型</p>
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * <p>名称</p>
    */
    @SerializedName("AssetName")
    @Expose
    private String AssetName;

    /**
     * Get <p>YAML</p> 
     * @return YamlContent <p>YAML</p>
     */
    public String getYamlContent() {
        return this.YamlContent;
    }

    /**
     * Set <p>YAML</p>
     * @param YamlContent <p>YAML</p>
     */
    public void setYamlContent(String YamlContent) {
        this.YamlContent = YamlContent;
    }

    /**
     * Get <p>类型</p> 
     * @return AssetType <p>类型</p>
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set <p>类型</p>
     * @param AssetType <p>类型</p>
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
    }

    /**
     * Get <p>名称</p> 
     * @return AssetName <p>名称</p>
     */
    public String getAssetName() {
        return this.AssetName;
    }

    /**
     * Set <p>名称</p>
     * @param AssetName <p>名称</p>
     */
    public void setAssetName(String AssetName) {
        this.AssetName = AssetName;
    }

    public ExportYamlRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportYamlRsp(ExportYamlRsp source) {
        if (source.YamlContent != null) {
            this.YamlContent = new String(source.YamlContent);
        }
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.AssetName != null) {
            this.AssetName = new String(source.AssetName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "YamlContent", this.YamlContent);
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamSimple(map, prefix + "AssetName", this.AssetName);

    }
}

