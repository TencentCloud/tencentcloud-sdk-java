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

public class Supplier extends AbstractModel {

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
    * 调用对话补全的 Path 自1.9.9.4起本参数生效
    */
    @SerializedName("PathSuffix")
    @Expose
    private String PathSuffix;

    /**
    * 查询响应仅返回 Key，不返回 Value。 修改时 Key 非空且 Value 为空表示保留原 Value，Key 与 Value 都为空表示清空鉴权。
    */
    @SerializedName("AuthorizationHTTPHeader")
    @Expose
    private AuthorizationHTTPHeader AuthorizationHTTPHeader;

    /**
    * 负责人列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AdministratorList")
    @Expose
    private UserBriefInfo [] AdministratorList;

    /**
    * 该供应商下的模型配置列表，至少一个元素
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelInfoList")
    @Expose
    private EvalModelInfo [] ModelInfoList;

    /**
    * 创建响应和查询响应返回；修改供应商时必填
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
    * 创建者
    */
    @SerializedName("Creator")
    @Expose
    private UserBriefInfo Creator;

    /**
    * 更新时间
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 创建时间
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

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
     * Get 调用对话补全的 Path 自1.9.9.4起本参数生效 
     * @return PathSuffix 调用对话补全的 Path 自1.9.9.4起本参数生效
     */
    public String getPathSuffix() {
        return this.PathSuffix;
    }

    /**
     * Set 调用对话补全的 Path 自1.9.9.4起本参数生效
     * @param PathSuffix 调用对话补全的 Path 自1.9.9.4起本参数生效
     */
    public void setPathSuffix(String PathSuffix) {
        this.PathSuffix = PathSuffix;
    }

    /**
     * Get 查询响应仅返回 Key，不返回 Value。 修改时 Key 非空且 Value 为空表示保留原 Value，Key 与 Value 都为空表示清空鉴权。 
     * @return AuthorizationHTTPHeader 查询响应仅返回 Key，不返回 Value。 修改时 Key 非空且 Value 为空表示保留原 Value，Key 与 Value 都为空表示清空鉴权。
     */
    public AuthorizationHTTPHeader getAuthorizationHTTPHeader() {
        return this.AuthorizationHTTPHeader;
    }

    /**
     * Set 查询响应仅返回 Key，不返回 Value。 修改时 Key 非空且 Value 为空表示保留原 Value，Key 与 Value 都为空表示清空鉴权。
     * @param AuthorizationHTTPHeader 查询响应仅返回 Key，不返回 Value。 修改时 Key 非空且 Value 为空表示保留原 Value，Key 与 Value 都为空表示清空鉴权。
     */
    public void setAuthorizationHTTPHeader(AuthorizationHTTPHeader AuthorizationHTTPHeader) {
        this.AuthorizationHTTPHeader = AuthorizationHTTPHeader;
    }

    /**
     * Get 负责人列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AdministratorList 负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public UserBriefInfo [] getAdministratorList() {
        return this.AdministratorList;
    }

    /**
     * Set 负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param AdministratorList 负责人列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAdministratorList(UserBriefInfo [] AdministratorList) {
        this.AdministratorList = AdministratorList;
    }

    /**
     * Get 该供应商下的模型配置列表，至少一个元素
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelInfoList 该供应商下的模型配置列表，至少一个元素
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModelInfo [] getModelInfoList() {
        return this.ModelInfoList;
    }

    /**
     * Set 该供应商下的模型配置列表，至少一个元素
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelInfoList 该供应商下的模型配置列表，至少一个元素
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelInfoList(EvalModelInfo [] ModelInfoList) {
        this.ModelInfoList = ModelInfoList;
    }

    /**
     * Get 创建响应和查询响应返回；修改供应商时必填 
     * @return SupplierId 创建响应和查询响应返回；修改供应商时必填
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 创建响应和查询响应返回；修改供应商时必填
     * @param SupplierId 创建响应和查询响应返回；修改供应商时必填
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    /**
     * Get 创建者 
     * @return Creator 创建者
     */
    public UserBriefInfo getCreator() {
        return this.Creator;
    }

    /**
     * Set 创建者
     * @param Creator 创建者
     */
    public void setCreator(UserBriefInfo Creator) {
        this.Creator = Creator;
    }

    /**
     * Get 更新时间 
     * @return UpdateTime 更新时间
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间
     * @param UpdateTime 更新时间
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get 创建时间 
     * @return CreateTime 创建时间
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间
     * @param CreateTime 创建时间
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    public Supplier() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Supplier(Supplier source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.URL != null) {
            this.URL = new String(source.URL);
        }
        if (source.PathSuffix != null) {
            this.PathSuffix = new String(source.PathSuffix);
        }
        if (source.AuthorizationHTTPHeader != null) {
            this.AuthorizationHTTPHeader = new AuthorizationHTTPHeader(source.AuthorizationHTTPHeader);
        }
        if (source.AdministratorList != null) {
            this.AdministratorList = new UserBriefInfo[source.AdministratorList.length];
            for (int i = 0; i < source.AdministratorList.length; i++) {
                this.AdministratorList[i] = new UserBriefInfo(source.AdministratorList[i]);
            }
        }
        if (source.ModelInfoList != null) {
            this.ModelInfoList = new EvalModelInfo[source.ModelInfoList.length];
            for (int i = 0; i < source.ModelInfoList.length; i++) {
                this.ModelInfoList[i] = new EvalModelInfo(source.ModelInfoList[i]);
            }
        }
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
        if (source.Creator != null) {
            this.Creator = new UserBriefInfo(source.Creator);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "URL", this.URL);
        this.setParamSimple(map, prefix + "PathSuffix", this.PathSuffix);
        this.setParamObj(map, prefix + "AuthorizationHTTPHeader.", this.AuthorizationHTTPHeader);
        this.setParamArrayObj(map, prefix + "AdministratorList.", this.AdministratorList);
        this.setParamArrayObj(map, prefix + "ModelInfoList.", this.ModelInfoList);
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);
        this.setParamObj(map, prefix + "Creator.", this.Creator);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);

    }
}

