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

public class InviteConsortiumMemberRequest extends AbstractModel {

    /**
    * <p>模块名称</p>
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
    * <p>成员名称</p>
    */
    @SerializedName("MemberName")
    @Expose
    private String MemberName;

    /**
    * <p>成员账号</p>
    */
    @SerializedName("MemberUin")
    @Expose
    private String MemberUin;

    /**
    * <p>联盟ID</p>
    */
    @SerializedName("ConsortiumId")
    @Expose
    private Long ConsortiumId;

    /**
    * <p>邀请成员Appid</p>
    */
    @SerializedName("MemberAppId")
    @Expose
    private String MemberAppId;

    /**
    * <p>成员电话</p>
    */
    @SerializedName("PhoneNumber")
    @Expose
    private String PhoneNumber;

    /**
    * <p>成员邮箱</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>备注</p>
    */
    @SerializedName("Notes")
    @Expose
    private String Notes;

    /**
    * <p>邀请原因</p>
    */
    @SerializedName("InviteReason")
    @Expose
    private String InviteReason;

    /**
     * Get <p>模块名称</p> 
     * @return Module <p>模块名称</p>
     */
    public String getModule() {
        return this.Module;
    }

    /**
     * Set <p>模块名称</p>
     * @param Module <p>模块名称</p>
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
     * Get <p>成员账号</p> 
     * @return MemberUin <p>成员账号</p>
     */
    public String getMemberUin() {
        return this.MemberUin;
    }

    /**
     * Set <p>成员账号</p>
     * @param MemberUin <p>成员账号</p>
     */
    public void setMemberUin(String MemberUin) {
        this.MemberUin = MemberUin;
    }

    /**
     * Get <p>联盟ID</p> 
     * @return ConsortiumId <p>联盟ID</p>
     */
    public Long getConsortiumId() {
        return this.ConsortiumId;
    }

    /**
     * Set <p>联盟ID</p>
     * @param ConsortiumId <p>联盟ID</p>
     */
    public void setConsortiumId(Long ConsortiumId) {
        this.ConsortiumId = ConsortiumId;
    }

    /**
     * Get <p>邀请成员Appid</p> 
     * @return MemberAppId <p>邀请成员Appid</p>
     */
    public String getMemberAppId() {
        return this.MemberAppId;
    }

    /**
     * Set <p>邀请成员Appid</p>
     * @param MemberAppId <p>邀请成员Appid</p>
     */
    public void setMemberAppId(String MemberAppId) {
        this.MemberAppId = MemberAppId;
    }

    /**
     * Get <p>成员电话</p> 
     * @return PhoneNumber <p>成员电话</p>
     */
    public String getPhoneNumber() {
        return this.PhoneNumber;
    }

    /**
     * Set <p>成员电话</p>
     * @param PhoneNumber <p>成员电话</p>
     */
    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    /**
     * Get <p>成员邮箱</p> 
     * @return Email <p>成员邮箱</p>
     */
    public String getEmail() {
        return this.Email;
    }

    /**
     * Set <p>成员邮箱</p>
     * @param Email <p>成员邮箱</p>
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * Get <p>备注</p> 
     * @return Notes <p>备注</p>
     */
    public String getNotes() {
        return this.Notes;
    }

    /**
     * Set <p>备注</p>
     * @param Notes <p>备注</p>
     */
    public void setNotes(String Notes) {
        this.Notes = Notes;
    }

    /**
     * Get <p>邀请原因</p> 
     * @return InviteReason <p>邀请原因</p>
     */
    public String getInviteReason() {
        return this.InviteReason;
    }

    /**
     * Set <p>邀请原因</p>
     * @param InviteReason <p>邀请原因</p>
     */
    public void setInviteReason(String InviteReason) {
        this.InviteReason = InviteReason;
    }

    public InviteConsortiumMemberRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InviteConsortiumMemberRequest(InviteConsortiumMemberRequest source) {
        if (source.Module != null) {
            this.Module = new String(source.Module);
        }
        if (source.Operation != null) {
            this.Operation = new String(source.Operation);
        }
        if (source.MemberName != null) {
            this.MemberName = new String(source.MemberName);
        }
        if (source.MemberUin != null) {
            this.MemberUin = new String(source.MemberUin);
        }
        if (source.ConsortiumId != null) {
            this.ConsortiumId = new Long(source.ConsortiumId);
        }
        if (source.MemberAppId != null) {
            this.MemberAppId = new String(source.MemberAppId);
        }
        if (source.PhoneNumber != null) {
            this.PhoneNumber = new String(source.PhoneNumber);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.Notes != null) {
            this.Notes = new String(source.Notes);
        }
        if (source.InviteReason != null) {
            this.InviteReason = new String(source.InviteReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Module", this.Module);
        this.setParamSimple(map, prefix + "Operation", this.Operation);
        this.setParamSimple(map, prefix + "MemberName", this.MemberName);
        this.setParamSimple(map, prefix + "MemberUin", this.MemberUin);
        this.setParamSimple(map, prefix + "ConsortiumId", this.ConsortiumId);
        this.setParamSimple(map, prefix + "MemberAppId", this.MemberAppId);
        this.setParamSimple(map, prefix + "PhoneNumber", this.PhoneNumber);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "Notes", this.Notes);
        this.setParamSimple(map, prefix + "InviteReason", this.InviteReason);

    }
}

