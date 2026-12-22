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

public class BillUsageDetail extends AbstractModel {

    /**
    * <p>合同流程ID，为32位字符串。<br>可登录腾讯电子签控制台，在 &quot;合同&quot;-&gt;&quot;合同中心&quot; 中查看某个合同的FlowId(在页面中展示为合同ID)。</p>
    */
    @SerializedName("FlowId")
    @Expose
    private String FlowId;

    /**
    * <p>合同经办人名称<br>如果有多个经办人用分号隔开。</p>
    */
    @SerializedName("OperatorName")
    @Expose
    private String OperatorName;

    /**
    * <p>发起方组织机构名称</p>
    */
    @SerializedName("CreateOrganizationName")
    @Expose
    private String CreateOrganizationName;

    /**
    * <p>合同流程的名称。</p>
    */
    @SerializedName("FlowName")
    @Expose
    private String FlowName;

    /**
    * <p>当前合同状态,如下是状态码对应的状态。</p><ul><li>**0**: 还没有发起</li><li>**1**: 等待签署</li><li>**2**: 部分签署 </li><li>**3**: 拒签</li><li>**4**: 已签署 </li><li>**5**: 已过期 </li><li>**6**: 已撤销 </li><li>**7**: 还没有预发起</li><li>**8**: 等待填写</li><li>**9**: 部分填写 </li><li>**10**: 拒签</li><li>**11**: 已解除</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>查询的套餐类型<br>对应关系如下:</p><ul><li>**CloudEnterprise**: 企业版合同</li><li>**SingleSignature**: 单方签章</li><li>**NoAuthSign**: 形式签</li><li>**AutoSign**: 单据处方自动签</li><li>**CloudProve**: 签署报告</li><li>**VerificationReport**: 公证处核验报告</li><li>**CloudOnlineSign**: 腾讯会议在线签约</li><li>**ChannelWeCard**: 微工卡</li><li>**ZhiXinChain**: 区块链存证服务</li><li>**SignFlow**: 合同套餐</li><li>**SignFace**: 签署意愿（人脸识别）</li><li>**SignSMS**: 签署意愿（短信）</li><li>**FlowNotify**: 短信通知</li><li>**VideoSign**: 视频签署</li><li>**AuthShuangLu**: 人脸视频双录</li><li>**AuthShuangLuHyV1**: 视频双录V1</li><li>**AuthShuangLuHyV2**: 视频双录V2</li><li>**SignPassword**: 签署意愿（密码）</li><li>**PersonalEssAuth**: 签署人实名（腾讯电子签认证）</li><li>**PersonalEssAuthFace**: 个人认证（人脸识别）</li><li>**PersonalEssAuthFaceHyV1**: 人脸核验V1</li><li>**PersonalEssAuthFaceHyV2**: 人脸核验V2</li><li>**PersonalEssAuthOperator**: 个人认证（运营商三要素）</li><li>**PersonalThirdAuth**: 签署人实名（信任第三方认证）</li><li>**OrgEssAuth**: 签署企业实名</li><li>**AuthService**: 企业工商信息查询</li><li>**AIComparison**: 智能合同对比</li><li>**AIExtraction**: 智能合同提取</li><li>**AIReview**: 智能风险审查</li><li>**FlowPreview**: 合同预览</li><li>**FlowCancel**: 合同撤销</li><li>**ChannelAccount**: 子客企业账号</li></ul>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>合同使用量<br>注: <code>如果消耗类型是撤销返还，此值为负值代表返还的合同数量</code></p>
    */
    @SerializedName("UseCount")
    @Expose
    private Long UseCount;

    /**
    * <p>消耗的时间戳，格式为Unix标准时间戳（秒）。</p>
    */
    @SerializedName("CostTime")
    @Expose
    private Long CostTime;

    /**
    * <p>消耗的套餐名称</p>
    */
    @SerializedName("QuotaName")
    @Expose
    private String QuotaName;

    /**
    * <p>消耗类型<br><strong>1</strong>.扣费<br><strong>2</strong>.撤销返还</p>
    */
    @SerializedName("CostType")
    @Expose
    private Long CostType;

    /**
    * <p>备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
     * Get <p>合同流程ID，为32位字符串。<br>可登录腾讯电子签控制台，在 &quot;合同&quot;-&gt;&quot;合同中心&quot; 中查看某个合同的FlowId(在页面中展示为合同ID)。</p> 
     * @return FlowId <p>合同流程ID，为32位字符串。<br>可登录腾讯电子签控制台，在 &quot;合同&quot;-&gt;&quot;合同中心&quot; 中查看某个合同的FlowId(在页面中展示为合同ID)。</p>
     */
    public String getFlowId() {
        return this.FlowId;
    }

    /**
     * Set <p>合同流程ID，为32位字符串。<br>可登录腾讯电子签控制台，在 &quot;合同&quot;-&gt;&quot;合同中心&quot; 中查看某个合同的FlowId(在页面中展示为合同ID)。</p>
     * @param FlowId <p>合同流程ID，为32位字符串。<br>可登录腾讯电子签控制台，在 &quot;合同&quot;-&gt;&quot;合同中心&quot; 中查看某个合同的FlowId(在页面中展示为合同ID)。</p>
     */
    public void setFlowId(String FlowId) {
        this.FlowId = FlowId;
    }

    /**
     * Get <p>合同经办人名称<br>如果有多个经办人用分号隔开。</p> 
     * @return OperatorName <p>合同经办人名称<br>如果有多个经办人用分号隔开。</p>
     */
    public String getOperatorName() {
        return this.OperatorName;
    }

    /**
     * Set <p>合同经办人名称<br>如果有多个经办人用分号隔开。</p>
     * @param OperatorName <p>合同经办人名称<br>如果有多个经办人用分号隔开。</p>
     */
    public void setOperatorName(String OperatorName) {
        this.OperatorName = OperatorName;
    }

    /**
     * Get <p>发起方组织机构名称</p> 
     * @return CreateOrganizationName <p>发起方组织机构名称</p>
     */
    public String getCreateOrganizationName() {
        return this.CreateOrganizationName;
    }

    /**
     * Set <p>发起方组织机构名称</p>
     * @param CreateOrganizationName <p>发起方组织机构名称</p>
     */
    public void setCreateOrganizationName(String CreateOrganizationName) {
        this.CreateOrganizationName = CreateOrganizationName;
    }

    /**
     * Get <p>合同流程的名称。</p> 
     * @return FlowName <p>合同流程的名称。</p>
     */
    public String getFlowName() {
        return this.FlowName;
    }

    /**
     * Set <p>合同流程的名称。</p>
     * @param FlowName <p>合同流程的名称。</p>
     */
    public void setFlowName(String FlowName) {
        this.FlowName = FlowName;
    }

    /**
     * Get <p>当前合同状态,如下是状态码对应的状态。</p><ul><li>**0**: 还没有发起</li><li>**1**: 等待签署</li><li>**2**: 部分签署 </li><li>**3**: 拒签</li><li>**4**: 已签署 </li><li>**5**: 已过期 </li><li>**6**: 已撤销 </li><li>**7**: 还没有预发起</li><li>**8**: 等待填写</li><li>**9**: 部分填写 </li><li>**10**: 拒签</li><li>**11**: 已解除</li></ul> 
     * @return Status <p>当前合同状态,如下是状态码对应的状态。</p><ul><li>**0**: 还没有发起</li><li>**1**: 等待签署</li><li>**2**: 部分签署 </li><li>**3**: 拒签</li><li>**4**: 已签署 </li><li>**5**: 已过期 </li><li>**6**: 已撤销 </li><li>**7**: 还没有预发起</li><li>**8**: 等待填写</li><li>**9**: 部分填写 </li><li>**10**: 拒签</li><li>**11**: 已解除</li></ul>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>当前合同状态,如下是状态码对应的状态。</p><ul><li>**0**: 还没有发起</li><li>**1**: 等待签署</li><li>**2**: 部分签署 </li><li>**3**: 拒签</li><li>**4**: 已签署 </li><li>**5**: 已过期 </li><li>**6**: 已撤销 </li><li>**7**: 还没有预发起</li><li>**8**: 等待填写</li><li>**9**: 部分填写 </li><li>**10**: 拒签</li><li>**11**: 已解除</li></ul>
     * @param Status <p>当前合同状态,如下是状态码对应的状态。</p><ul><li>**0**: 还没有发起</li><li>**1**: 等待签署</li><li>**2**: 部分签署 </li><li>**3**: 拒签</li><li>**4**: 已签署 </li><li>**5**: 已过期 </li><li>**6**: 已撤销 </li><li>**7**: 还没有预发起</li><li>**8**: 等待填写</li><li>**9**: 部分填写 </li><li>**10**: 拒签</li><li>**11**: 已解除</li></ul>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>查询的套餐类型<br>对应关系如下:</p><ul><li>**CloudEnterprise**: 企业版合同</li><li>**SingleSignature**: 单方签章</li><li>**NoAuthSign**: 形式签</li><li>**AutoSign**: 单据处方自动签</li><li>**CloudProve**: 签署报告</li><li>**VerificationReport**: 公证处核验报告</li><li>**CloudOnlineSign**: 腾讯会议在线签约</li><li>**ChannelWeCard**: 微工卡</li><li>**ZhiXinChain**: 区块链存证服务</li><li>**SignFlow**: 合同套餐</li><li>**SignFace**: 签署意愿（人脸识别）</li><li>**SignSMS**: 签署意愿（短信）</li><li>**FlowNotify**: 短信通知</li><li>**VideoSign**: 视频签署</li><li>**AuthShuangLu**: 人脸视频双录</li><li>**AuthShuangLuHyV1**: 视频双录V1</li><li>**AuthShuangLuHyV2**: 视频双录V2</li><li>**SignPassword**: 签署意愿（密码）</li><li>**PersonalEssAuth**: 签署人实名（腾讯电子签认证）</li><li>**PersonalEssAuthFace**: 个人认证（人脸识别）</li><li>**PersonalEssAuthFaceHyV1**: 人脸核验V1</li><li>**PersonalEssAuthFaceHyV2**: 人脸核验V2</li><li>**PersonalEssAuthOperator**: 个人认证（运营商三要素）</li><li>**PersonalThirdAuth**: 签署人实名（信任第三方认证）</li><li>**OrgEssAuth**: 签署企业实名</li><li>**AuthService**: 企业工商信息查询</li><li>**AIComparison**: 智能合同对比</li><li>**AIExtraction**: 智能合同提取</li><li>**AIReview**: 智能风险审查</li><li>**FlowPreview**: 合同预览</li><li>**FlowCancel**: 合同撤销</li><li>**ChannelAccount**: 子客企业账号</li></ul> 
     * @return QuotaType <p>查询的套餐类型<br>对应关系如下:</p><ul><li>**CloudEnterprise**: 企业版合同</li><li>**SingleSignature**: 单方签章</li><li>**NoAuthSign**: 形式签</li><li>**AutoSign**: 单据处方自动签</li><li>**CloudProve**: 签署报告</li><li>**VerificationReport**: 公证处核验报告</li><li>**CloudOnlineSign**: 腾讯会议在线签约</li><li>**ChannelWeCard**: 微工卡</li><li>**ZhiXinChain**: 区块链存证服务</li><li>**SignFlow**: 合同套餐</li><li>**SignFace**: 签署意愿（人脸识别）</li><li>**SignSMS**: 签署意愿（短信）</li><li>**FlowNotify**: 短信通知</li><li>**VideoSign**: 视频签署</li><li>**AuthShuangLu**: 人脸视频双录</li><li>**AuthShuangLuHyV1**: 视频双录V1</li><li>**AuthShuangLuHyV2**: 视频双录V2</li><li>**SignPassword**: 签署意愿（密码）</li><li>**PersonalEssAuth**: 签署人实名（腾讯电子签认证）</li><li>**PersonalEssAuthFace**: 个人认证（人脸识别）</li><li>**PersonalEssAuthFaceHyV1**: 人脸核验V1</li><li>**PersonalEssAuthFaceHyV2**: 人脸核验V2</li><li>**PersonalEssAuthOperator**: 个人认证（运营商三要素）</li><li>**PersonalThirdAuth**: 签署人实名（信任第三方认证）</li><li>**OrgEssAuth**: 签署企业实名</li><li>**AuthService**: 企业工商信息查询</li><li>**AIComparison**: 智能合同对比</li><li>**AIExtraction**: 智能合同提取</li><li>**AIReview**: 智能风险审查</li><li>**FlowPreview**: 合同预览</li><li>**FlowCancel**: 合同撤销</li><li>**ChannelAccount**: 子客企业账号</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>查询的套餐类型<br>对应关系如下:</p><ul><li>**CloudEnterprise**: 企业版合同</li><li>**SingleSignature**: 单方签章</li><li>**NoAuthSign**: 形式签</li><li>**AutoSign**: 单据处方自动签</li><li>**CloudProve**: 签署报告</li><li>**VerificationReport**: 公证处核验报告</li><li>**CloudOnlineSign**: 腾讯会议在线签约</li><li>**ChannelWeCard**: 微工卡</li><li>**ZhiXinChain**: 区块链存证服务</li><li>**SignFlow**: 合同套餐</li><li>**SignFace**: 签署意愿（人脸识别）</li><li>**SignSMS**: 签署意愿（短信）</li><li>**FlowNotify**: 短信通知</li><li>**VideoSign**: 视频签署</li><li>**AuthShuangLu**: 人脸视频双录</li><li>**AuthShuangLuHyV1**: 视频双录V1</li><li>**AuthShuangLuHyV2**: 视频双录V2</li><li>**SignPassword**: 签署意愿（密码）</li><li>**PersonalEssAuth**: 签署人实名（腾讯电子签认证）</li><li>**PersonalEssAuthFace**: 个人认证（人脸识别）</li><li>**PersonalEssAuthFaceHyV1**: 人脸核验V1</li><li>**PersonalEssAuthFaceHyV2**: 人脸核验V2</li><li>**PersonalEssAuthOperator**: 个人认证（运营商三要素）</li><li>**PersonalThirdAuth**: 签署人实名（信任第三方认证）</li><li>**OrgEssAuth**: 签署企业实名</li><li>**AuthService**: 企业工商信息查询</li><li>**AIComparison**: 智能合同对比</li><li>**AIExtraction**: 智能合同提取</li><li>**AIReview**: 智能风险审查</li><li>**FlowPreview**: 合同预览</li><li>**FlowCancel**: 合同撤销</li><li>**ChannelAccount**: 子客企业账号</li></ul>
     * @param QuotaType <p>查询的套餐类型<br>对应关系如下:</p><ul><li>**CloudEnterprise**: 企业版合同</li><li>**SingleSignature**: 单方签章</li><li>**NoAuthSign**: 形式签</li><li>**AutoSign**: 单据处方自动签</li><li>**CloudProve**: 签署报告</li><li>**VerificationReport**: 公证处核验报告</li><li>**CloudOnlineSign**: 腾讯会议在线签约</li><li>**ChannelWeCard**: 微工卡</li><li>**ZhiXinChain**: 区块链存证服务</li><li>**SignFlow**: 合同套餐</li><li>**SignFace**: 签署意愿（人脸识别）</li><li>**SignSMS**: 签署意愿（短信）</li><li>**FlowNotify**: 短信通知</li><li>**VideoSign**: 视频签署</li><li>**AuthShuangLu**: 人脸视频双录</li><li>**AuthShuangLuHyV1**: 视频双录V1</li><li>**AuthShuangLuHyV2**: 视频双录V2</li><li>**SignPassword**: 签署意愿（密码）</li><li>**PersonalEssAuth**: 签署人实名（腾讯电子签认证）</li><li>**PersonalEssAuthFace**: 个人认证（人脸识别）</li><li>**PersonalEssAuthFaceHyV1**: 人脸核验V1</li><li>**PersonalEssAuthFaceHyV2**: 人脸核验V2</li><li>**PersonalEssAuthOperator**: 个人认证（运营商三要素）</li><li>**PersonalThirdAuth**: 签署人实名（信任第三方认证）</li><li>**OrgEssAuth**: 签署企业实名</li><li>**AuthService**: 企业工商信息查询</li><li>**AIComparison**: 智能合同对比</li><li>**AIExtraction**: 智能合同提取</li><li>**AIReview**: 智能风险审查</li><li>**FlowPreview**: 合同预览</li><li>**FlowCancel**: 合同撤销</li><li>**ChannelAccount**: 子客企业账号</li></ul>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>合同使用量<br>注: <code>如果消耗类型是撤销返还，此值为负值代表返还的合同数量</code></p> 
     * @return UseCount <p>合同使用量<br>注: <code>如果消耗类型是撤销返还，此值为负值代表返还的合同数量</code></p>
     */
    public Long getUseCount() {
        return this.UseCount;
    }

    /**
     * Set <p>合同使用量<br>注: <code>如果消耗类型是撤销返还，此值为负值代表返还的合同数量</code></p>
     * @param UseCount <p>合同使用量<br>注: <code>如果消耗类型是撤销返还，此值为负值代表返还的合同数量</code></p>
     */
    public void setUseCount(Long UseCount) {
        this.UseCount = UseCount;
    }

    /**
     * Get <p>消耗的时间戳，格式为Unix标准时间戳（秒）。</p> 
     * @return CostTime <p>消耗的时间戳，格式为Unix标准时间戳（秒）。</p>
     */
    public Long getCostTime() {
        return this.CostTime;
    }

    /**
     * Set <p>消耗的时间戳，格式为Unix标准时间戳（秒）。</p>
     * @param CostTime <p>消耗的时间戳，格式为Unix标准时间戳（秒）。</p>
     */
    public void setCostTime(Long CostTime) {
        this.CostTime = CostTime;
    }

    /**
     * Get <p>消耗的套餐名称</p> 
     * @return QuotaName <p>消耗的套餐名称</p>
     */
    public String getQuotaName() {
        return this.QuotaName;
    }

    /**
     * Set <p>消耗的套餐名称</p>
     * @param QuotaName <p>消耗的套餐名称</p>
     */
    public void setQuotaName(String QuotaName) {
        this.QuotaName = QuotaName;
    }

    /**
     * Get <p>消耗类型<br><strong>1</strong>.扣费<br><strong>2</strong>.撤销返还</p> 
     * @return CostType <p>消耗类型<br><strong>1</strong>.扣费<br><strong>2</strong>.撤销返还</p>
     */
    public Long getCostType() {
        return this.CostType;
    }

    /**
     * Set <p>消耗类型<br><strong>1</strong>.扣费<br><strong>2</strong>.撤销返还</p>
     * @param CostType <p>消耗类型<br><strong>1</strong>.扣费<br><strong>2</strong>.撤销返还</p>
     */
    public void setCostType(Long CostType) {
        this.CostType = CostType;
    }

    /**
     * Get <p>备注</p> 
     * @return Remark <p>备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注</p>
     * @param Remark <p>备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    public BillUsageDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BillUsageDetail(BillUsageDetail source) {
        if (source.FlowId != null) {
            this.FlowId = new String(source.FlowId);
        }
        if (source.OperatorName != null) {
            this.OperatorName = new String(source.OperatorName);
        }
        if (source.CreateOrganizationName != null) {
            this.CreateOrganizationName = new String(source.CreateOrganizationName);
        }
        if (source.FlowName != null) {
            this.FlowName = new String(source.FlowName);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.UseCount != null) {
            this.UseCount = new Long(source.UseCount);
        }
        if (source.CostTime != null) {
            this.CostTime = new Long(source.CostTime);
        }
        if (source.QuotaName != null) {
            this.QuotaName = new String(source.QuotaName);
        }
        if (source.CostType != null) {
            this.CostType = new Long(source.CostType);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FlowId", this.FlowId);
        this.setParamSimple(map, prefix + "OperatorName", this.OperatorName);
        this.setParamSimple(map, prefix + "CreateOrganizationName", this.CreateOrganizationName);
        this.setParamSimple(map, prefix + "FlowName", this.FlowName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "UseCount", this.UseCount);
        this.setParamSimple(map, prefix + "CostTime", this.CostTime);
        this.setParamSimple(map, prefix + "QuotaName", this.QuotaName);
        this.setParamSimple(map, prefix + "CostType", this.CostType);
        this.setParamSimple(map, prefix + "Remark", this.Remark);

    }
}

