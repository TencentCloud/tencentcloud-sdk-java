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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EvaluationModelSupplierBrief extends AbstractModel {

    /**
    * 供应商 ID
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
    * 供应商名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 供应商服务地址
    */
    @SerializedName("URL")
    @Expose
    private String URL;

    /**
    * 调用对话补全的 Path
    */
    @SerializedName("PathSuffix")
    @Expose
    private String PathSuffix;

    /**
    * 供应商负责人列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AdministratorList")
    @Expose
    private UserBriefInfo [] AdministratorList;

    /**
     * Get 供应商 ID 
     * @return SupplierId 供应商 ID
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 供应商 ID
     * @param SupplierId 供应商 ID
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    /**
     * Get 供应商名称 
     * @return Name 供应商名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 供应商名称
     * @param Name 供应商名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 供应商服务地址 
     * @return URL 供应商服务地址
     */
    public String getURL() {
        return this.URL;
    }

    /**
     * Set 供应商服务地址
     * @param URL 供应商服务地址
     */
    public void setURL(String URL) {
        this.URL = URL;
    }

    /**
     * Get 调用对话补全的 Path 
     * @return PathSuffix 调用对话补全的 Path
     */
    public String getPathSuffix() {
        return this.PathSuffix;
    }

    /**
     * Set 调用对话补全的 Path
     * @param PathSuffix 调用对话补全的 Path
     */
    public void setPathSuffix(String PathSuffix) {
        this.PathSuffix = PathSuffix;
    }

    /**
     * Get 供应商负责人列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AdministratorList 供应商负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public UserBriefInfo [] getAdministratorList() {
        return this.AdministratorList;
    }

    /**
     * Set 供应商负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param AdministratorList 供应商负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAdministratorList(UserBriefInfo [] AdministratorList) {
        this.AdministratorList = AdministratorList;
    }

    public EvaluationModelSupplierBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationModelSupplierBrief(EvaluationModelSupplierBrief source) {
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.URL != null) {
            this.URL = new String(source.URL);
        }
        if (source.PathSuffix != null) {
            this.PathSuffix = new String(source.PathSuffix);
        }
        if (source.AdministratorList != null) {
            this.AdministratorList = new UserBriefInfo[source.AdministratorList.length];
            for (int i = 0; i < source.AdministratorList.length; i++) {
                this.AdministratorList[i] = new UserBriefInfo(source.AdministratorList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "URL", this.URL);
        this.setParamSimple(map, prefix + "PathSuffix", this.PathSuffix);
        this.setParamArrayObj(map, prefix + "AdministratorList.", this.AdministratorList);

    }
}

