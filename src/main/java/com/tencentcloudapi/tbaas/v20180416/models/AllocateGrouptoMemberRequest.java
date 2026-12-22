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
package com.tencentcloudapi.tbaas.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AllocateGrouptoMemberRequest extends AbstractModel {

    /**
    * <p>模块名</p>
    */
    @SerializedName("Module")
    @Expose
    private String Module;

    /**
    * <p>操作名</p>
    */
    @SerializedName("Operation")
    @Expose
    private String Operation;

    /**
    * <p>网络ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>当前组织ID</p>
    */
    @SerializedName("GroupId")
    @Expose
    private Long GroupId;

    /**
    * <p>成员名称</p>
    */
    @SerializedName("MemberName")
    @Expose
    private String MemberName;

    /**
    * <p>成员账号ID</p>
    */
    @SerializedName("MemberUin")
    @Expose
    private String MemberUin;

    /**
    * <p>成员appid</p>
    */
    @SerializedName("MemberAppid")
    @Expose
    private String MemberAppid;

    /**
    * <p>待分配组织ID</p>
    */
    @SerializedName("AllocateGroupId")
    @Expose
    private Long AllocateGroupId;

    /**
     * Get <p>模块名</p> 
     * @return Module <p>模块名</p>
     */
    public String getModule() {
        return this.Module;
    }

    /**
     * Set <p>模块名</p>
     * @param Module <p>模块名</p>
     */
    public void setModule(String Module) {
        this.Module = Module;
    }

    /**
     * Get <p>操作名</p> 
     * @return Operation <p>操作名</p>
     */
    public String getOperation() {
        return this.Operation;
    }

    /**
     * Set <p>操作名</p>
     * @param Operation <p>操作名</p>
     */
    public void setOperation(String Operation) {
        this.Operation = Operation;
    }

    /**
     * Get <p>网络ID</p> 
     * @return ClusterId <p>网络ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>网络ID</p>
     * @param ClusterId <p>网络ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>当前组织ID</p> 
     * @return GroupId <p>当前组织ID</p>
     */
    public Long getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>当前组织ID</p>
     * @param GroupId <p>当前组织ID</p>
     */
    public void setGroupId(Long GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>成员名称</p> 
     * @return MemberName <p>成员名称</p>
     */
    public String getMemberName() {
        return this.MemberName;
    }

    /**
     * Set <p>成员名称</p>
     * @param MemberName <p>成员名称</p>
     */
    public void setMemberName(String MemberName) {
        this.MemberName = MemberName;
    }

    /**
     * Get <p>成员账号ID</p> 
     * @return MemberUin <p>成员账号ID</p>
     */
    public String getMemberUin() {
        return this.MemberUin;
    }

    /**
     * Set <p>成员账号ID</p>
     * @param MemberUin <p>成员账号ID</p>
     */
    public void setMemberUin(String MemberUin) {
        this.MemberUin = MemberUin;
    }

    /**
     * Get <p>成员appid</p> 
     * @return MemberAppid <p>成员appid</p>
     */
    public String getMemberAppid() {
        return this.MemberAppid;
    }

    /**
     * Set <p>成员appid</p>
     * @param MemberAppid <p>成员appid</p>
     */
    public void setMemberAppid(String MemberAppid) {
        this.MemberAppid = MemberAppid;
    }

    /**
     * Get <p>待分配组织ID</p> 
     * @return AllocateGroupId <p>待分配组织ID</p>
     */
    public Long getAllocateGroupId() {
        return this.AllocateGroupId;
    }

    /**
     * Set <p>待分配组织ID</p>
     * @param AllocateGroupId <p>待分配组织ID</p>
     */
    public void setAllocateGroupId(Long AllocateGroupId) {
        this.AllocateGroupId = AllocateGroupId;
    }

    public AllocateGrouptoMemberRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AllocateGrouptoMemberRequest(AllocateGrouptoMemberRequest source) {
        if (source.Module != null) {
            this.Module = new String(source.Module);
        }
        if (source.Operation != null) {
            this.Operation = new String(source.Operation);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.GroupId != null) {
            this.GroupId = new Long(source.GroupId);
        }
        if (source.MemberName != null) {
            this.MemberName = new String(source.MemberName);
        }
        if (source.MemberUin != null) {
            this.MemberUin = new String(source.MemberUin);
        }
        if (source.MemberAppid != null) {
            this.MemberAppid = new String(source.MemberAppid);
        }
        if (source.AllocateGroupId != null) {
            this.AllocateGroupId = new Long(source.AllocateGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Module", this.Module);
        this.setParamSimple(map, prefix + "Operation", this.Operation);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "MemberName", this.MemberName);
        this.setParamSimple(map, prefix + "MemberUin", this.MemberUin);
        this.setParamSimple(map, prefix + "MemberAppid", this.MemberAppid);
        this.setParamSimple(map, prefix + "AllocateGroupId", this.AllocateGroupId);

    }
}

