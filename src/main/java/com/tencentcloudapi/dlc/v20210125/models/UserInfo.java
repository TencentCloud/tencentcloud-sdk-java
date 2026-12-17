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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UserInfo extends AbstractModel {

    /**
    * <p>用户Id，和子用户uin相同</p>
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * <p>用户描述信息，方便区分不同用户</p>
    */
    @SerializedName("UserDescription")
    @Expose
    private String UserDescription;

    /**
    * <p>单独给用户绑定的权限集合</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PolicySet")
    @Expose
    private Policy [] PolicySet;

    /**
    * <p>当前用户的创建者</p>
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * <p>创建时间，格式如2021-07-28 16:19:32</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>关联的工作组集合</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WorkGroupSet")
    @Expose
    private WorkGroupMessage [] WorkGroupSet;

    /**
    * <p>是否是主账号</p>
    */
    @SerializedName("IsOwner")
    @Expose
    private Boolean IsOwner;

    /**
    * <p>用户类型。ADMIN：管理员 COMMON：普通用户。</p>
    */
    @SerializedName("UserType")
    @Expose
    private String UserType;

    /**
    * <p>用户别名</p>
    */
    @SerializedName("UserAlias")
    @Expose
    private String UserAlias;

    /**
    * <p>账号类型</p>
    */
    @SerializedName("AccountType")
    @Expose
    private String AccountType;

    /**
    * <p>policy集合长度</p><p>单位：个</p><p>默认值：1</p>
    */
    @SerializedName("PolicySetLength")
    @Expose
    private Long PolicySetLength;

    /**
    * <p>workgroup集合长度</p><p>单位：个</p><p>默认值：1</p>
    */
    @SerializedName("WorkGroupSetLength")
    @Expose
    private Long WorkGroupSetLength;

    /**
     * Get <p>用户Id，和子用户uin相同</p> 
     * @return UserId <p>用户Id，和子用户uin相同</p>
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>用户Id，和子用户uin相同</p>
     * @param UserId <p>用户Id，和子用户uin相同</p>
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get <p>用户描述信息，方便区分不同用户</p> 
     * @return UserDescription <p>用户描述信息，方便区分不同用户</p>
     */
    public String getUserDescription() {
        return this.UserDescription;
    }

    /**
     * Set <p>用户描述信息，方便区分不同用户</p>
     * @param UserDescription <p>用户描述信息，方便区分不同用户</p>
     */
    public void setUserDescription(String UserDescription) {
        this.UserDescription = UserDescription;
    }

    /**
     * Get <p>单独给用户绑定的权限集合</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PolicySet <p>单独给用户绑定的权限集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Policy [] getPolicySet() {
        return this.PolicySet;
    }

    /**
     * Set <p>单独给用户绑定的权限集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PolicySet <p>单独给用户绑定的权限集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPolicySet(Policy [] PolicySet) {
        this.PolicySet = PolicySet;
    }

    /**
     * Get <p>当前用户的创建者</p> 
     * @return Creator <p>当前用户的创建者</p>
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set <p>当前用户的创建者</p>
     * @param Creator <p>当前用户的创建者</p>
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get <p>创建时间，格式如2021-07-28 16:19:32</p> 
     * @return CreateTime <p>创建时间，格式如2021-07-28 16:19:32</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间，格式如2021-07-28 16:19:32</p>
     * @param CreateTime <p>创建时间，格式如2021-07-28 16:19:32</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>关联的工作组集合</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WorkGroupSet <p>关联的工作组集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public WorkGroupMessage [] getWorkGroupSet() {
        return this.WorkGroupSet;
    }

    /**
     * Set <p>关联的工作组集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param WorkGroupSet <p>关联的工作组集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWorkGroupSet(WorkGroupMessage [] WorkGroupSet) {
        this.WorkGroupSet = WorkGroupSet;
    }

    /**
     * Get <p>是否是主账号</p> 
     * @return IsOwner <p>是否是主账号</p>
     */
    public Boolean getIsOwner() {
        return this.IsOwner;
    }

    /**
     * Set <p>是否是主账号</p>
     * @param IsOwner <p>是否是主账号</p>
     */
    public void setIsOwner(Boolean IsOwner) {
        this.IsOwner = IsOwner;
    }

    /**
     * Get <p>用户类型。ADMIN：管理员 COMMON：普通用户。</p> 
     * @return UserType <p>用户类型。ADMIN：管理员 COMMON：普通用户。</p>
     */
    public String getUserType() {
        return this.UserType;
    }

    /**
     * Set <p>用户类型。ADMIN：管理员 COMMON：普通用户。</p>
     * @param UserType <p>用户类型。ADMIN：管理员 COMMON：普通用户。</p>
     */
    public void setUserType(String UserType) {
        this.UserType = UserType;
    }

    /**
     * Get <p>用户别名</p> 
     * @return UserAlias <p>用户别名</p>
     */
    public String getUserAlias() {
        return this.UserAlias;
    }

    /**
     * Set <p>用户别名</p>
     * @param UserAlias <p>用户别名</p>
     */
    public void setUserAlias(String UserAlias) {
        this.UserAlias = UserAlias;
    }

    /**
     * Get <p>账号类型</p> 
     * @return AccountType <p>账号类型</p>
     */
    public String getAccountType() {
        return this.AccountType;
    }

    /**
     * Set <p>账号类型</p>
     * @param AccountType <p>账号类型</p>
     */
    public void setAccountType(String AccountType) {
        this.AccountType = AccountType;
    }

    /**
     * Get <p>policy集合长度</p><p>单位：个</p><p>默认值：1</p> 
     * @return PolicySetLength <p>policy集合长度</p><p>单位：个</p><p>默认值：1</p>
     */
    public Long getPolicySetLength() {
        return this.PolicySetLength;
    }

    /**
     * Set <p>policy集合长度</p><p>单位：个</p><p>默认值：1</p>
     * @param PolicySetLength <p>policy集合长度</p><p>单位：个</p><p>默认值：1</p>
     */
    public void setPolicySetLength(Long PolicySetLength) {
        this.PolicySetLength = PolicySetLength;
    }

    /**
     * Get <p>workgroup集合长度</p><p>单位：个</p><p>默认值：1</p> 
     * @return WorkGroupSetLength <p>workgroup集合长度</p><p>单位：个</p><p>默认值：1</p>
     */
    public Long getWorkGroupSetLength() {
        return this.WorkGroupSetLength;
    }

    /**
     * Set <p>workgroup集合长度</p><p>单位：个</p><p>默认值：1</p>
     * @param WorkGroupSetLength <p>workgroup集合长度</p><p>单位：个</p><p>默认值：1</p>
     */
    public void setWorkGroupSetLength(Long WorkGroupSetLength) {
        this.WorkGroupSetLength = WorkGroupSetLength;
    }

    public UserInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserInfo(UserInfo source) {
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.UserDescription != null) {
            this.UserDescription = new String(source.UserDescription);
        }
        if (source.PolicySet != null) {
            this.PolicySet = new Policy[source.PolicySet.length];
            for (int i = 0; i < source.PolicySet.length; i++) {
                this.PolicySet[i] = new Policy(source.PolicySet[i]);
            }
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.WorkGroupSet != null) {
            this.WorkGroupSet = new WorkGroupMessage[source.WorkGroupSet.length];
            for (int i = 0; i < source.WorkGroupSet.length; i++) {
                this.WorkGroupSet[i] = new WorkGroupMessage(source.WorkGroupSet[i]);
            }
        }
        if (source.IsOwner != null) {
            this.IsOwner = new Boolean(source.IsOwner);
        }
        if (source.UserType != null) {
            this.UserType = new String(source.UserType);
        }
        if (source.UserAlias != null) {
            this.UserAlias = new String(source.UserAlias);
        }
        if (source.AccountType != null) {
            this.AccountType = new String(source.AccountType);
        }
        if (source.PolicySetLength != null) {
            this.PolicySetLength = new Long(source.PolicySetLength);
        }
        if (source.WorkGroupSetLength != null) {
            this.WorkGroupSetLength = new Long(source.WorkGroupSetLength);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "UserDescription", this.UserDescription);
        this.setParamArrayObj(map, prefix + "PolicySet.", this.PolicySet);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArrayObj(map, prefix + "WorkGroupSet.", this.WorkGroupSet);
        this.setParamSimple(map, prefix + "IsOwner", this.IsOwner);
        this.setParamSimple(map, prefix + "UserType", this.UserType);
        this.setParamSimple(map, prefix + "UserAlias", this.UserAlias);
        this.setParamSimple(map, prefix + "AccountType", this.AccountType);
        this.setParamSimple(map, prefix + "PolicySetLength", this.PolicySetLength);
        this.setParamSimple(map, prefix + "WorkGroupSetLength", this.WorkGroupSetLength);

    }
}

