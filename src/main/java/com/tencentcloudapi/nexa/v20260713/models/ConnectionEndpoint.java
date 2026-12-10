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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ConnectionEndpoint extends AbstractModel {

    /**
    * <p>连接方式英文标识，如 MySQL、ArrowFlightSQL、LanceDB、IcebergREST、OpenSearch、SearchDashboard</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>连接方式标题（控制台条目名称），如 MySQL 协议、Arrow Flight SQL</p>
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>连接方式说明文案，描述该接入方式适用的场景</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>连接地址，格式为 {VIP}:{端口}，如 10.0.15.25:3306。未开启（closed）或开启中（opening）时为空字符串</p>
    */
    @SerializedName("Address")
    @Expose
    private String Address;

    /**
    * <p>开通状态。取值：closed-未开启、opening-开启中（已提交开通，云巢尚未完成绑定）、opened-已开启</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>开通状态中文描述，与 Status 对应：未开启 / 开启中 / 已开启</p>
    */
    @SerializedName("StatusDesc")
    @Expose
    private String StatusDesc;

    /**
     * Get <p>连接方式英文标识，如 MySQL、ArrowFlightSQL、LanceDB、IcebergREST、OpenSearch、SearchDashboard</p> 
     * @return Name <p>连接方式英文标识，如 MySQL、ArrowFlightSQL、LanceDB、IcebergREST、OpenSearch、SearchDashboard</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>连接方式英文标识，如 MySQL、ArrowFlightSQL、LanceDB、IcebergREST、OpenSearch、SearchDashboard</p>
     * @param Name <p>连接方式英文标识，如 MySQL、ArrowFlightSQL、LanceDB、IcebergREST、OpenSearch、SearchDashboard</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>连接方式标题（控制台条目名称），如 MySQL 协议、Arrow Flight SQL</p> 
     * @return Title <p>连接方式标题（控制台条目名称），如 MySQL 协议、Arrow Flight SQL</p>
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>连接方式标题（控制台条目名称），如 MySQL 协议、Arrow Flight SQL</p>
     * @param Title <p>连接方式标题（控制台条目名称），如 MySQL 协议、Arrow Flight SQL</p>
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>连接方式说明文案，描述该接入方式适用的场景</p> 
     * @return Description <p>连接方式说明文案，描述该接入方式适用的场景</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>连接方式说明文案，描述该接入方式适用的场景</p>
     * @param Description <p>连接方式说明文案，描述该接入方式适用的场景</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>连接地址，格式为 {VIP}:{端口}，如 10.0.15.25:3306。未开启（closed）或开启中（opening）时为空字符串</p> 
     * @return Address <p>连接地址，格式为 {VIP}:{端口}，如 10.0.15.25:3306。未开启（closed）或开启中（opening）时为空字符串</p>
     */
    public String getAddress() {
        return this.Address;
    }

    /**
     * Set <p>连接地址，格式为 {VIP}:{端口}，如 10.0.15.25:3306。未开启（closed）或开启中（opening）时为空字符串</p>
     * @param Address <p>连接地址，格式为 {VIP}:{端口}，如 10.0.15.25:3306。未开启（closed）或开启中（opening）时为空字符串</p>
     */
    public void setAddress(String Address) {
        this.Address = Address;
    }

    /**
     * Get <p>开通状态。取值：closed-未开启、opening-开启中（已提交开通，云巢尚未完成绑定）、opened-已开启</p> 
     * @return Status <p>开通状态。取值：closed-未开启、opening-开启中（已提交开通，云巢尚未完成绑定）、opened-已开启</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>开通状态。取值：closed-未开启、opening-开启中（已提交开通，云巢尚未完成绑定）、opened-已开启</p>
     * @param Status <p>开通状态。取值：closed-未开启、opening-开启中（已提交开通，云巢尚未完成绑定）、opened-已开启</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>开通状态中文描述，与 Status 对应：未开启 / 开启中 / 已开启</p> 
     * @return StatusDesc <p>开通状态中文描述，与 Status 对应：未开启 / 开启中 / 已开启</p>
     */
    public String getStatusDesc() {
        return this.StatusDesc;
    }

    /**
     * Set <p>开通状态中文描述，与 Status 对应：未开启 / 开启中 / 已开启</p>
     * @param StatusDesc <p>开通状态中文描述，与 Status 对应：未开启 / 开启中 / 已开启</p>
     */
    public void setStatusDesc(String StatusDesc) {
        this.StatusDesc = StatusDesc;
    }

    public ConnectionEndpoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConnectionEndpoint(ConnectionEndpoint source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Address != null) {
            this.Address = new String(source.Address);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StatusDesc != null) {
            this.StatusDesc = new String(source.StatusDesc);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Address", this.Address);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StatusDesc", this.StatusDesc);

    }
}

