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

public class AuthData extends AbstractModel {

    /**
    * <p>成员类型:0个人，1企业</p>
    */
    @SerializedName("MemberType")
    @Expose
    private String MemberType;

    /**
    * <p>成员名称:个人姓名或企业名称</p>
    */
    @SerializedName("MemberName")
    @Expose
    private String MemberName;

    /**
    * <p>成员地域:0大陆、1港澳、2台湾、3外籍</p>
    */
    @SerializedName("MemberArea")
    @Expose
    private String MemberArea;

    /**
    * <p>实名认证方式:0未知，1有效证件，2财富通，3银行卡，4微信，5手Q</p>
    */
    @SerializedName("AuthType")
    @Expose
    private String AuthType;

    /**
    * <p>企业认证类型:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
    */
    @SerializedName("AuthenticateType")
    @Expose
    private String AuthenticateType;

    /**
    * <p>证件类型:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
    */
    @SerializedName("IdCardType")
    @Expose
    private String IdCardType;

    /**
    * <p>证件号码:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
    */
    @SerializedName("IdCard")
    @Expose
    private String IdCard;

    /**
    * <p>组织结构代码:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
    */
    @SerializedName("OrgCode")
    @Expose
    private String OrgCode;

    /**
    * <p>企业联系人</p>
    */
    @SerializedName("Contact")
    @Expose
    private String Contact;

    /**
    * <p>实名认证通过时间</p>
    */
    @SerializedName("PassTime")
    @Expose
    private String PassTime;

    /**
    * <p>地址</p>
    */
    @SerializedName("Address")
    @Expose
    private String Address;

    /**
     * Get <p>成员类型:0个人，1企业</p> 
     * @return MemberType <p>成员类型:0个人，1企业</p>
     */
    public String getMemberType() {
        return this.MemberType;
    }

    /**
     * Set <p>成员类型:0个人，1企业</p>
     * @param MemberType <p>成员类型:0个人，1企业</p>
     */
    public void setMemberType(String MemberType) {
        this.MemberType = MemberType;
    }

    /**
     * Get <p>成员名称:个人姓名或企业名称</p> 
     * @return MemberName <p>成员名称:个人姓名或企业名称</p>
     */
    public String getMemberName() {
        return this.MemberName;
    }

    /**
     * Set <p>成员名称:个人姓名或企业名称</p>
     * @param MemberName <p>成员名称:个人姓名或企业名称</p>
     */
    public void setMemberName(String MemberName) {
        this.MemberName = MemberName;
    }

    /**
     * Get <p>成员地域:0大陆、1港澳、2台湾、3外籍</p> 
     * @return MemberArea <p>成员地域:0大陆、1港澳、2台湾、3外籍</p>
     */
    public String getMemberArea() {
        return this.MemberArea;
    }

    /**
     * Set <p>成员地域:0大陆、1港澳、2台湾、3外籍</p>
     * @param MemberArea <p>成员地域:0大陆、1港澳、2台湾、3外籍</p>
     */
    public void setMemberArea(String MemberArea) {
        this.MemberArea = MemberArea;
    }

    /**
     * Get <p>实名认证方式:0未知，1有效证件，2财富通，3银行卡，4微信，5手Q</p> 
     * @return AuthType <p>实名认证方式:0未知，1有效证件，2财富通，3银行卡，4微信，5手Q</p>
     */
    public String getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>实名认证方式:0未知，1有效证件，2财富通，3银行卡，4微信，5手Q</p>
     * @param AuthType <p>实名认证方式:0未知，1有效证件，2财富通，3银行卡，4微信，5手Q</p>
     */
    public void setAuthType(String AuthType) {
        this.AuthType = AuthType;
    }

    /**
     * Get <p>企业认证类型:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p> 
     * @return AuthenticateType <p>企业认证类型:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     */
    public String getAuthenticateType() {
        return this.AuthenticateType;
    }

    /**
     * Set <p>企业认证类型:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     * @param AuthenticateType <p>企业认证类型:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     */
    public void setAuthenticateType(String AuthenticateType) {
        this.AuthenticateType = AuthenticateType;
    }

    /**
     * Get <p>证件类型:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p> 
     * @return IdCardType <p>证件类型:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     */
    public String getIdCardType() {
        return this.IdCardType;
    }

    /**
     * Set <p>证件类型:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     * @param IdCardType <p>证件类型:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     */
    public void setIdCardType(String IdCardType) {
        this.IdCardType = IdCardType;
    }

    /**
     * Get <p>证件号码:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p> 
     * @return IdCard <p>证件号码:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     */
    public String getIdCard() {
        return this.IdCard;
    }

    /**
     * Set <p>证件号码:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     * @param IdCard <p>证件号码:身份证号/护照/回乡证/台胞证/营业执照号/社会信用代码</p>
     */
    public void setIdCard(String IdCard) {
        this.IdCard = IdCard;
    }

    /**
     * Get <p>组织结构代码:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p> 
     * @return OrgCode <p>组织结构代码:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     */
    public String getOrgCode() {
        return this.OrgCode;
    }

    /**
     * Set <p>组织结构代码:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     * @param OrgCode <p>组织结构代码:0营业执照号认证,1社会信用代码认证,2非盈利机构认证；type=1时才关注这个字段</p>
     */
    public void setOrgCode(String OrgCode) {
        this.OrgCode = OrgCode;
    }

    /**
     * Get <p>企业联系人</p> 
     * @return Contact <p>企业联系人</p>
     */
    public String getContact() {
        return this.Contact;
    }

    /**
     * Set <p>企业联系人</p>
     * @param Contact <p>企业联系人</p>
     */
    public void setContact(String Contact) {
        this.Contact = Contact;
    }

    /**
     * Get <p>实名认证通过时间</p> 
     * @return PassTime <p>实名认证通过时间</p>
     */
    public String getPassTime() {
        return this.PassTime;
    }

    /**
     * Set <p>实名认证通过时间</p>
     * @param PassTime <p>实名认证通过时间</p>
     */
    public void setPassTime(String PassTime) {
        this.PassTime = PassTime;
    }

    /**
     * Get <p>地址</p> 
     * @return Address <p>地址</p>
     */
    public String getAddress() {
        return this.Address;
    }

    /**
     * Set <p>地址</p>
     * @param Address <p>地址</p>
     */
    public void setAddress(String Address) {
        this.Address = Address;
    }

    public AuthData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AuthData(AuthData source) {
        if (source.MemberType != null) {
            this.MemberType = new String(source.MemberType);
        }
        if (source.MemberName != null) {
            this.MemberName = new String(source.MemberName);
        }
        if (source.MemberArea != null) {
            this.MemberArea = new String(source.MemberArea);
        }
        if (source.AuthType != null) {
            this.AuthType = new String(source.AuthType);
        }
        if (source.AuthenticateType != null) {
            this.AuthenticateType = new String(source.AuthenticateType);
        }
        if (source.IdCardType != null) {
            this.IdCardType = new String(source.IdCardType);
        }
        if (source.IdCard != null) {
            this.IdCard = new String(source.IdCard);
        }
        if (source.OrgCode != null) {
            this.OrgCode = new String(source.OrgCode);
        }
        if (source.Contact != null) {
            this.Contact = new String(source.Contact);
        }
        if (source.PassTime != null) {
            this.PassTime = new String(source.PassTime);
        }
        if (source.Address != null) {
            this.Address = new String(source.Address);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MemberType", this.MemberType);
        this.setParamSimple(map, prefix + "MemberName", this.MemberName);
        this.setParamSimple(map, prefix + "MemberArea", this.MemberArea);
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamSimple(map, prefix + "AuthenticateType", this.AuthenticateType);
        this.setParamSimple(map, prefix + "IdCardType", this.IdCardType);
        this.setParamSimple(map, prefix + "IdCard", this.IdCard);
        this.setParamSimple(map, prefix + "OrgCode", this.OrgCode);
        this.setParamSimple(map, prefix + "Contact", this.Contact);
        this.setParamSimple(map, prefix + "PassTime", this.PassTime);
        this.setParamSimple(map, prefix + "Address", this.Address);

    }
}

