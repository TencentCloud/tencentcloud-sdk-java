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
package com.tencentcloudapi.ess.v20201111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyOrganizationBusinessInfoRequest extends AbstractModel {

    /**
    * <p>执行本接口操作的员工信息。<br>注: <code>在调用此接口时，请确保指定的员工已获得所需的接口调用权限，并具备接口传入的相应资源的数据权限。</code></p>
    */
    @SerializedName("Operator")
    @Expose
    private UserInfo Operator;

    /**
    * <p>代理相关应用信息，如集团主企业代子企业操作的场景中ProxyOrganizationId必填</p>
    */
    @SerializedName("Agent")
    @Expose
    private Agent Agent;

    /**
    * <p>企业营业执照或相关证照图片的 resourceId，需提前通过<a href="https://qian.tencent.com/developers/companyApis/templatesAndFiles/UploadFiles">上传文件接口</a>获取后传入。<br>注意：电子签<b>不会</b>对上传的营业执照图片做 OCR 识别，该图片仅作为企业信息变更的凭证留存；企业最新的名称、法人、地址等信息仍需通过本接口的其它字段显式传入。</p>
    */
    @SerializedName("BizLicenseResourceId")
    @Expose
    private String BizLicenseResourceId;

    /**
    * <p>变更后的最新工商登记企业名称。<br>仅当企业名称发生变更时传入，未变更则不传（系统自动沿用电子签侧当前企业名称）。<br></p>
    */
    @SerializedName("OrganizationName")
    @Expose
    private String OrganizationName;

    /**
    * <p>变更后的企业注册地址。<br>仅当地址发生变更时传入，未变更则不传；传入后系统会自动解析省/市/区。<br></p>
    */
    @SerializedName("Address")
    @Expose
    private String Address;

    /**
    * <p>变更后的最新工商登记法人姓名。<br>仅当法人发生变更时传入，未变更则不传（系统自动沿用当前法人姓名）。</p>
    */
    @SerializedName("LegalName")
    @Expose
    private String LegalName;

    /**
    * <p>新法人的手机号。<br>仅当法人发生变更时传入，用于向新法人发送短信通知。<br>需为合法的手机号或固定电话格式。</p>
    */
    @SerializedName("NewLegalMobile")
    @Expose
    private String NewLegalMobile;

    /**
    * <p>变更后的企业类型。<br>仅当企业类型发生变更时传入，未变更则不传（沿用当前类型）。<br>目前仅支持个体工商户（INDIVIDUALBIZ）变更为企业（ENTERPRISE）。</p><p>枚举值：</p><ul><li>INDIVIDUALBIZ： 个体工商户</li><li>ENTERPRISE： 企业</li></ul>
    */
    @SerializedName("OrganizationType")
    @Expose
    private String OrganizationType;

    /**
    * <p>被打标企业（目标企业）organization_id<br>当企业调用创建<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成企业认证链接，用户通过链接认证企业，生成的子企业Id.长度须32 位。可通过回调<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>或者接口<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a></p><p>注意：<br><strong>传入时须同时传SubAdminUserId；</strong><br>被打标企业（目标企业）的子企业 ID（organization_id）。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会生成对应的子企业 ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a><br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a><br>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubAdminUserId。</p>
    */
    @SerializedName("SubOrganizationId")
    @Expose
    private String SubOrganizationId;

    /**
    * <p>被打标企业（目标企业）userId，与 SubOrganizationId 成对传入。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会返回对应的子企业操作人ID，也称超管ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>  参数为AdminUserId<br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a> 参数为AuthRecords[].OperatorUserId</p><p>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubOrganizationId。</p>
    */
    @SerializedName("SubAdminUserId")
    @Expose
    private String SubAdminUserId;

    /**
     * Get <p>执行本接口操作的员工信息。<br>注: <code>在调用此接口时，请确保指定的员工已获得所需的接口调用权限，并具备接口传入的相应资源的数据权限。</code></p> 
     * @return Operator <p>执行本接口操作的员工信息。<br>注: <code>在调用此接口时，请确保指定的员工已获得所需的接口调用权限，并具备接口传入的相应资源的数据权限。</code></p>
     */
    public UserInfo getOperator() {
        return this.Operator;
    }

    /**
     * Set <p>执行本接口操作的员工信息。<br>注: <code>在调用此接口时，请确保指定的员工已获得所需的接口调用权限，并具备接口传入的相应资源的数据权限。</code></p>
     * @param Operator <p>执行本接口操作的员工信息。<br>注: <code>在调用此接口时，请确保指定的员工已获得所需的接口调用权限，并具备接口传入的相应资源的数据权限。</code></p>
     */
    public void setOperator(UserInfo Operator) {
        this.Operator = Operator;
    }

    /**
     * Get <p>代理相关应用信息，如集团主企业代子企业操作的场景中ProxyOrganizationId必填</p> 
     * @return Agent <p>代理相关应用信息，如集团主企业代子企业操作的场景中ProxyOrganizationId必填</p>
     */
    public Agent getAgent() {
        return this.Agent;
    }

    /**
     * Set <p>代理相关应用信息，如集团主企业代子企业操作的场景中ProxyOrganizationId必填</p>
     * @param Agent <p>代理相关应用信息，如集团主企业代子企业操作的场景中ProxyOrganizationId必填</p>
     */
    public void setAgent(Agent Agent) {
        this.Agent = Agent;
    }

    /**
     * Get <p>企业营业执照或相关证照图片的 resourceId，需提前通过<a href="https://qian.tencent.com/developers/companyApis/templatesAndFiles/UploadFiles">上传文件接口</a>获取后传入。<br>注意：电子签<b>不会</b>对上传的营业执照图片做 OCR 识别，该图片仅作为企业信息变更的凭证留存；企业最新的名称、法人、地址等信息仍需通过本接口的其它字段显式传入。</p> 
     * @return BizLicenseResourceId <p>企业营业执照或相关证照图片的 resourceId，需提前通过<a href="https://qian.tencent.com/developers/companyApis/templatesAndFiles/UploadFiles">上传文件接口</a>获取后传入。<br>注意：电子签<b>不会</b>对上传的营业执照图片做 OCR 识别，该图片仅作为企业信息变更的凭证留存；企业最新的名称、法人、地址等信息仍需通过本接口的其它字段显式传入。</p>
     */
    public String getBizLicenseResourceId() {
        return this.BizLicenseResourceId;
    }

    /**
     * Set <p>企业营业执照或相关证照图片的 resourceId，需提前通过<a href="https://qian.tencent.com/developers/companyApis/templatesAndFiles/UploadFiles">上传文件接口</a>获取后传入。<br>注意：电子签<b>不会</b>对上传的营业执照图片做 OCR 识别，该图片仅作为企业信息变更的凭证留存；企业最新的名称、法人、地址等信息仍需通过本接口的其它字段显式传入。</p>
     * @param BizLicenseResourceId <p>企业营业执照或相关证照图片的 resourceId，需提前通过<a href="https://qian.tencent.com/developers/companyApis/templatesAndFiles/UploadFiles">上传文件接口</a>获取后传入。<br>注意：电子签<b>不会</b>对上传的营业执照图片做 OCR 识别，该图片仅作为企业信息变更的凭证留存；企业最新的名称、法人、地址等信息仍需通过本接口的其它字段显式传入。</p>
     */
    public void setBizLicenseResourceId(String BizLicenseResourceId) {
        this.BizLicenseResourceId = BizLicenseResourceId;
    }

    /**
     * Get <p>变更后的最新工商登记企业名称。<br>仅当企业名称发生变更时传入，未变更则不传（系统自动沿用电子签侧当前企业名称）。<br></p> 
     * @return OrganizationName <p>变更后的最新工商登记企业名称。<br>仅当企业名称发生变更时传入，未变更则不传（系统自动沿用电子签侧当前企业名称）。<br></p>
     */
    public String getOrganizationName() {
        return this.OrganizationName;
    }

    /**
     * Set <p>变更后的最新工商登记企业名称。<br>仅当企业名称发生变更时传入，未变更则不传（系统自动沿用电子签侧当前企业名称）。<br></p>
     * @param OrganizationName <p>变更后的最新工商登记企业名称。<br>仅当企业名称发生变更时传入，未变更则不传（系统自动沿用电子签侧当前企业名称）。<br></p>
     */
    public void setOrganizationName(String OrganizationName) {
        this.OrganizationName = OrganizationName;
    }

    /**
     * Get <p>变更后的企业注册地址。<br>仅当地址发生变更时传入，未变更则不传；传入后系统会自动解析省/市/区。<br></p> 
     * @return Address <p>变更后的企业注册地址。<br>仅当地址发生变更时传入，未变更则不传；传入后系统会自动解析省/市/区。<br></p>
     */
    public String getAddress() {
        return this.Address;
    }

    /**
     * Set <p>变更后的企业注册地址。<br>仅当地址发生变更时传入，未变更则不传；传入后系统会自动解析省/市/区。<br></p>
     * @param Address <p>变更后的企业注册地址。<br>仅当地址发生变更时传入，未变更则不传；传入后系统会自动解析省/市/区。<br></p>
     */
    public void setAddress(String Address) {
        this.Address = Address;
    }

    /**
     * Get <p>变更后的最新工商登记法人姓名。<br>仅当法人发生变更时传入，未变更则不传（系统自动沿用当前法人姓名）。</p> 
     * @return LegalName <p>变更后的最新工商登记法人姓名。<br>仅当法人发生变更时传入，未变更则不传（系统自动沿用当前法人姓名）。</p>
     */
    public String getLegalName() {
        return this.LegalName;
    }

    /**
     * Set <p>变更后的最新工商登记法人姓名。<br>仅当法人发生变更时传入，未变更则不传（系统自动沿用当前法人姓名）。</p>
     * @param LegalName <p>变更后的最新工商登记法人姓名。<br>仅当法人发生变更时传入，未变更则不传（系统自动沿用当前法人姓名）。</p>
     */
    public void setLegalName(String LegalName) {
        this.LegalName = LegalName;
    }

    /**
     * Get <p>新法人的手机号。<br>仅当法人发生变更时传入，用于向新法人发送短信通知。<br>需为合法的手机号或固定电话格式。</p> 
     * @return NewLegalMobile <p>新法人的手机号。<br>仅当法人发生变更时传入，用于向新法人发送短信通知。<br>需为合法的手机号或固定电话格式。</p>
     */
    public String getNewLegalMobile() {
        return this.NewLegalMobile;
    }

    /**
     * Set <p>新法人的手机号。<br>仅当法人发生变更时传入，用于向新法人发送短信通知。<br>需为合法的手机号或固定电话格式。</p>
     * @param NewLegalMobile <p>新法人的手机号。<br>仅当法人发生变更时传入，用于向新法人发送短信通知。<br>需为合法的手机号或固定电话格式。</p>
     */
    public void setNewLegalMobile(String NewLegalMobile) {
        this.NewLegalMobile = NewLegalMobile;
    }

    /**
     * Get <p>变更后的企业类型。<br>仅当企业类型发生变更时传入，未变更则不传（沿用当前类型）。<br>目前仅支持个体工商户（INDIVIDUALBIZ）变更为企业（ENTERPRISE）。</p><p>枚举值：</p><ul><li>INDIVIDUALBIZ： 个体工商户</li><li>ENTERPRISE： 企业</li></ul> 
     * @return OrganizationType <p>变更后的企业类型。<br>仅当企业类型发生变更时传入，未变更则不传（沿用当前类型）。<br>目前仅支持个体工商户（INDIVIDUALBIZ）变更为企业（ENTERPRISE）。</p><p>枚举值：</p><ul><li>INDIVIDUALBIZ： 个体工商户</li><li>ENTERPRISE： 企业</li></ul>
     */
    public String getOrganizationType() {
        return this.OrganizationType;
    }

    /**
     * Set <p>变更后的企业类型。<br>仅当企业类型发生变更时传入，未变更则不传（沿用当前类型）。<br>目前仅支持个体工商户（INDIVIDUALBIZ）变更为企业（ENTERPRISE）。</p><p>枚举值：</p><ul><li>INDIVIDUALBIZ： 个体工商户</li><li>ENTERPRISE： 企业</li></ul>
     * @param OrganizationType <p>变更后的企业类型。<br>仅当企业类型发生变更时传入，未变更则不传（沿用当前类型）。<br>目前仅支持个体工商户（INDIVIDUALBIZ）变更为企业（ENTERPRISE）。</p><p>枚举值：</p><ul><li>INDIVIDUALBIZ： 个体工商户</li><li>ENTERPRISE： 企业</li></ul>
     */
    public void setOrganizationType(String OrganizationType) {
        this.OrganizationType = OrganizationType;
    }

    /**
     * Get <p>被打标企业（目标企业）organization_id<br>当企业调用创建<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成企业认证链接，用户通过链接认证企业，生成的子企业Id.长度须32 位。可通过回调<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>或者接口<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a></p><p>注意：<br><strong>传入时须同时传SubAdminUserId；</strong><br>被打标企业（目标企业）的子企业 ID（organization_id）。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会生成对应的子企业 ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a><br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a><br>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubAdminUserId。</p> 
     * @return SubOrganizationId <p>被打标企业（目标企业）organization_id<br>当企业调用创建<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成企业认证链接，用户通过链接认证企业，生成的子企业Id.长度须32 位。可通过回调<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>或者接口<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a></p><p>注意：<br><strong>传入时须同时传SubAdminUserId；</strong><br>被打标企业（目标企业）的子企业 ID（organization_id）。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会生成对应的子企业 ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a><br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a><br>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubAdminUserId。</p>
     */
    public String getSubOrganizationId() {
        return this.SubOrganizationId;
    }

    /**
     * Set <p>被打标企业（目标企业）organization_id<br>当企业调用创建<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成企业认证链接，用户通过链接认证企业，生成的子企业Id.长度须32 位。可通过回调<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>或者接口<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a></p><p>注意：<br><strong>传入时须同时传SubAdminUserId；</strong><br>被打标企业（目标企业）的子企业 ID（organization_id）。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会生成对应的子企业 ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a><br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a><br>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubAdminUserId。</p>
     * @param SubOrganizationId <p>被打标企业（目标企业）organization_id<br>当企业调用创建<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成企业认证链接，用户通过链接认证企业，生成的子企业Id.长度须32 位。可通过回调<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>或者接口<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a></p><p>注意：<br><strong>传入时须同时传SubAdminUserId；</strong><br>被打标企业（目标企业）的子企业 ID（organization_id）。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会生成对应的子企业 ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a><br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a><br>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubAdminUserId。</p>
     */
    public void setSubOrganizationId(String SubOrganizationId) {
        this.SubOrganizationId = SubOrganizationId;
    }

    /**
     * Get <p>被打标企业（目标企业）userId，与 SubOrganizationId 成对传入。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会返回对应的子企业操作人ID，也称超管ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>  参数为AdminUserId<br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a> 参数为AuthRecords[].OperatorUserId</p><p>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubOrganizationId。</p> 
     * @return SubAdminUserId <p>被打标企业（目标企业）userId，与 SubOrganizationId 成对传入。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会返回对应的子企业操作人ID，也称超管ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>  参数为AdminUserId<br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a> 参数为AuthRecords[].OperatorUserId</p><p>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubOrganizationId。</p>
     */
    public String getSubAdminUserId() {
        return this.SubAdminUserId;
    }

    /**
     * Set <p>被打标企业（目标企业）userId，与 SubOrganizationId 成对传入。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会返回对应的子企业操作人ID，也称超管ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>  参数为AdminUserId<br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a> 参数为AuthRecords[].OperatorUserId</p><p>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubOrganizationId。</p>
     * @param SubAdminUserId <p>被打标企业（目标企业）userId，与 SubOrganizationId 成对传入。<br>企业调用<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateOrganizationAuthUrl/">企业认证链接</a>和<a href="https://qian.tencent.com/developers/companyApis/organizations/CreateBatchOrganizationAuthorizationUrl/">创建企业认证链接-单链接</a>生成认证链接后，用户通过该链接完成企业实名认证，系统会返回对应的子企业操作人ID，也称超管ID。<br>获取方式：<br> ⦁回调：<a href="https://qian.tencent.com/developers/company/callback_types_staffs#%E5%8D%81%E4%B8%80-%E4%BC%81%E4%B8%9A%E5%BC%95%E5%AF%BC%E4%BC%81%E4%B8%9A%E5%AE%9E%E5%90%8D%E8%AE%A4%E8%AF%81%E5%90%8E%E5%9B%9E%E8%B0%83">企业引导企业实名认证后回调</a>  参数为AdminUserId<br> ⦁接口：<a href="https://qian.tencent.com/developers/companyApis/staffs/DescribeOrganizationAuthStatus">查询待认证企业认证状态</a> 参数为AuthRecords[].OperatorUserId</p><p>长度限制： 32 位<br>注意：传入此参数时，须同时传入 SubOrganizationId。</p>
     */
    public void setSubAdminUserId(String SubAdminUserId) {
        this.SubAdminUserId = SubAdminUserId;
    }

    public ModifyOrganizationBusinessInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyOrganizationBusinessInfoRequest(ModifyOrganizationBusinessInfoRequest source) {
        if (source.Operator != null) {
            this.Operator = new UserInfo(source.Operator);
        }
        if (source.Agent != null) {
            this.Agent = new Agent(source.Agent);
        }
        if (source.BizLicenseResourceId != null) {
            this.BizLicenseResourceId = new String(source.BizLicenseResourceId);
        }
        if (source.OrganizationName != null) {
            this.OrganizationName = new String(source.OrganizationName);
        }
        if (source.Address != null) {
            this.Address = new String(source.Address);
        }
        if (source.LegalName != null) {
            this.LegalName = new String(source.LegalName);
        }
        if (source.NewLegalMobile != null) {
            this.NewLegalMobile = new String(source.NewLegalMobile);
        }
        if (source.OrganizationType != null) {
            this.OrganizationType = new String(source.OrganizationType);
        }
        if (source.SubOrganizationId != null) {
            this.SubOrganizationId = new String(source.SubOrganizationId);
        }
        if (source.SubAdminUserId != null) {
            this.SubAdminUserId = new String(source.SubAdminUserId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Operator.", this.Operator);
        this.setParamObj(map, prefix + "Agent.", this.Agent);
        this.setParamSimple(map, prefix + "BizLicenseResourceId", this.BizLicenseResourceId);
        this.setParamSimple(map, prefix + "OrganizationName", this.OrganizationName);
        this.setParamSimple(map, prefix + "Address", this.Address);
        this.setParamSimple(map, prefix + "LegalName", this.LegalName);
        this.setParamSimple(map, prefix + "NewLegalMobile", this.NewLegalMobile);
        this.setParamSimple(map, prefix + "OrganizationType", this.OrganizationType);
        this.setParamSimple(map, prefix + "SubOrganizationId", this.SubOrganizationId);
        this.setParamSimple(map, prefix + "SubAdminUserId", this.SubAdminUserId);

    }
}

