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
package com.tencentcloudapi.organization.v20210331.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateOrganizationMemberEmailBindRequest extends AbstractModel {

    /**
    * <p>成员Uin。</p>
    */
    @SerializedName("MemberUin")
    @Expose
    private Long MemberUin;

    /**
    * <p>绑定ID。可以通过<a href="https://cloud.tencent.com/document/product/850/93332">DescribeOrganizationMemberEmailBind</a>获取</p>
    */
    @SerializedName("BindId")
    @Expose
    private Long BindId;

    /**
    * <p>邮箱地址。</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>国际区号。</p>
    */
    @SerializedName("CountryCode")
    @Expose
    private String CountryCode;

    /**
    * <p>手机号。</p>
    */
    @SerializedName("Phone")
    @Expose
    private String Phone;

    /**
    * <p>是否同步联系手机</p><p>枚举值：</p><ul><li>true： 同步</li><li>false： 不同步</li></ul>
    */
    @SerializedName("IsSyncReceiver")
    @Expose
    private Boolean IsSyncReceiver;

    /**
     * Get <p>成员Uin。</p> 
     * @return MemberUin <p>成员Uin。</p>
     */
    public Long getMemberUin() {
        return this.MemberUin;
    }

    /**
     * Set <p>成员Uin。</p>
     * @param MemberUin <p>成员Uin。</p>
     */
    public void setMemberUin(Long MemberUin) {
        this.MemberUin = MemberUin;
    }

    /**
     * Get <p>绑定ID。可以通过<a href="https://cloud.tencent.com/document/product/850/93332">DescribeOrganizationMemberEmailBind</a>获取</p> 
     * @return BindId <p>绑定ID。可以通过<a href="https://cloud.tencent.com/document/product/850/93332">DescribeOrganizationMemberEmailBind</a>获取</p>
     */
    public Long getBindId() {
        return this.BindId;
    }

    /**
     * Set <p>绑定ID。可以通过<a href="https://cloud.tencent.com/document/product/850/93332">DescribeOrganizationMemberEmailBind</a>获取</p>
     * @param BindId <p>绑定ID。可以通过<a href="https://cloud.tencent.com/document/product/850/93332">DescribeOrganizationMemberEmailBind</a>获取</p>
     */
    public void setBindId(Long BindId) {
        this.BindId = BindId;
    }

    /**
     * Get <p>邮箱地址。</p> 
     * @return Email <p>邮箱地址。</p>
     */
    public String getEmail() {
        return this.Email;
    }

    /**
     * Set <p>邮箱地址。</p>
     * @param Email <p>邮箱地址。</p>
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * Get <p>国际区号。</p> 
     * @return CountryCode <p>国际区号。</p>
     */
    public String getCountryCode() {
        return this.CountryCode;
    }

    /**
     * Set <p>国际区号。</p>
     * @param CountryCode <p>国际区号。</p>
     */
    public void setCountryCode(String CountryCode) {
        this.CountryCode = CountryCode;
    }

    /**
     * Get <p>手机号。</p> 
     * @return Phone <p>手机号。</p>
     */
    public String getPhone() {
        return this.Phone;
    }

    /**
     * Set <p>手机号。</p>
     * @param Phone <p>手机号。</p>
     */
    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    /**
     * Get <p>是否同步联系手机</p><p>枚举值：</p><ul><li>true： 同步</li><li>false： 不同步</li></ul> 
     * @return IsSyncReceiver <p>是否同步联系手机</p><p>枚举值：</p><ul><li>true： 同步</li><li>false： 不同步</li></ul>
     */
    public Boolean getIsSyncReceiver() {
        return this.IsSyncReceiver;
    }

    /**
     * Set <p>是否同步联系手机</p><p>枚举值：</p><ul><li>true： 同步</li><li>false： 不同步</li></ul>
     * @param IsSyncReceiver <p>是否同步联系手机</p><p>枚举值：</p><ul><li>true： 同步</li><li>false： 不同步</li></ul>
     */
    public void setIsSyncReceiver(Boolean IsSyncReceiver) {
        this.IsSyncReceiver = IsSyncReceiver;
    }

    public UpdateOrganizationMemberEmailBindRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateOrganizationMemberEmailBindRequest(UpdateOrganizationMemberEmailBindRequest source) {
        if (source.MemberUin != null) {
            this.MemberUin = new Long(source.MemberUin);
        }
        if (source.BindId != null) {
            this.BindId = new Long(source.BindId);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.CountryCode != null) {
            this.CountryCode = new String(source.CountryCode);
        }
        if (source.Phone != null) {
            this.Phone = new String(source.Phone);
        }
        if (source.IsSyncReceiver != null) {
            this.IsSyncReceiver = new Boolean(source.IsSyncReceiver);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MemberUin", this.MemberUin);
        this.setParamSimple(map, prefix + "BindId", this.BindId);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "CountryCode", this.CountryCode);
        this.setParamSimple(map, prefix + "Phone", this.Phone);
        this.setParamSimple(map, prefix + "IsSyncReceiver", this.IsSyncReceiver);

    }
}

