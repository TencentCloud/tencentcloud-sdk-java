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
package com.tencentcloudapi.tdmq.v20200217.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateRocketMQVipInstanceRequest extends AbstractModel {

    /**
    * <p>实例名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>VPC信息</p>
    */
    @SerializedName("VpcInfo")
    @Expose
    private RocketMQVpcInfo VpcInfo;

    /**
    * <p>集群规格，支持规格有 1.通用型:rocket-vip-basic-0; 2.基础型:rocket-vip-basic-1; 3.标准型:rocket-vip-basic-2; 4.高阶Ⅰ型:rocket-vip-basic-3; 5.高阶Ⅱ型:rocket-vip-basic-4</p>
    */
    @SerializedName("Spec")
    @Expose
    private String Spec;

    /**
    * <p>单节点存储空间，GB为单位，最低100GB</p>
    */
    @SerializedName("StorageSize")
    @Expose
    private Long StorageSize;

    /**
    * <p>节点部署的可用区域ID列表，如广州一区，则是100001，具体可查询腾讯云官网</p>
    */
    @SerializedName("ZoneIds")
    @Expose
    private String [] ZoneIds;

    /**
    * <p>通用集群规格标识，新购通用集群时必填，从 <a href="https://cloud.tencent.com/document/api/1179/127066">DescribeRocketMQGeneralSKUs</a> 接口返回的 <a href="https://cloud.tencent.com/document/api/1179/46089#GeneralSKU">GeneralSKU</a> 字段获取。</p>
    */
    @SerializedName("GeneralSkuCode")
    @Expose
    private String GeneralSkuCode;

    /**
    * <p>节点数量，创建专享集群时必填</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * <p>是否开启公网</p>
    */
    @SerializedName("EnablePublic")
    @Expose
    private Boolean EnablePublic;

    /**
    * <p>公网带宽，在开启公网情况下为必传字段</p>
    */
    @SerializedName("Bandwidth")
    @Expose
    private Long Bandwidth;

    /**
    * <p>公网白名单</p>
    */
    @SerializedName("IpRules")
    @Expose
    private PublicAccessRule [] IpRules;

    /**
    * <p>公网是否按流量计费</p>
    */
    @SerializedName("BillingFlow")
    @Expose
    private Boolean BillingFlow;

    /**
    * <p>最大topic数量</p>
    */
    @SerializedName("MaxTopicNum")
    @Expose
    private Long MaxTopicNum;

    /**
    * <p>计费模式</p><p>枚举值：</p><ul><li>POSTPAID： 后付费</li><li>PREPAID： 预付费</li></ul>
    */
    @SerializedName("PayMode")
    @Expose
    private String PayMode;

    /**
    * <p>购买时长，月为单位</p>
    */
    @SerializedName("TimeSpan")
    @Expose
    private Long TimeSpan;

    /**
    * <p>是否自动续费</p>
    */
    @SerializedName("RenewFlag")
    @Expose
    private Long RenewFlag;

    /**
    * <p>标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>是否用于迁移上云，默认为false</p>
    */
    @SerializedName("SupportsMigrateToCloud")
    @Expose
    private Boolean SupportsMigrateToCloud;

    /**
     * Get <p>实例名称</p> 
     * @return Name <p>实例名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>实例名称</p>
     * @param Name <p>实例名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>VPC信息</p> 
     * @return VpcInfo <p>VPC信息</p>
     */
    public RocketMQVpcInfo getVpcInfo() {
        return this.VpcInfo;
    }

    /**
     * Set <p>VPC信息</p>
     * @param VpcInfo <p>VPC信息</p>
     */
    public void setVpcInfo(RocketMQVpcInfo VpcInfo) {
        this.VpcInfo = VpcInfo;
    }

    /**
     * Get <p>集群规格，支持规格有 1.通用型:rocket-vip-basic-0; 2.基础型:rocket-vip-basic-1; 3.标准型:rocket-vip-basic-2; 4.高阶Ⅰ型:rocket-vip-basic-3; 5.高阶Ⅱ型:rocket-vip-basic-4</p> 
     * @return Spec <p>集群规格，支持规格有 1.通用型:rocket-vip-basic-0; 2.基础型:rocket-vip-basic-1; 3.标准型:rocket-vip-basic-2; 4.高阶Ⅰ型:rocket-vip-basic-3; 5.高阶Ⅱ型:rocket-vip-basic-4</p>
     */
    public String getSpec() {
        return this.Spec;
    }

    /**
     * Set <p>集群规格，支持规格有 1.通用型:rocket-vip-basic-0; 2.基础型:rocket-vip-basic-1; 3.标准型:rocket-vip-basic-2; 4.高阶Ⅰ型:rocket-vip-basic-3; 5.高阶Ⅱ型:rocket-vip-basic-4</p>
     * @param Spec <p>集群规格，支持规格有 1.通用型:rocket-vip-basic-0; 2.基础型:rocket-vip-basic-1; 3.标准型:rocket-vip-basic-2; 4.高阶Ⅰ型:rocket-vip-basic-3; 5.高阶Ⅱ型:rocket-vip-basic-4</p>
     */
    public void setSpec(String Spec) {
        this.Spec = Spec;
    }

    /**
     * Get <p>单节点存储空间，GB为单位，最低100GB</p> 
     * @return StorageSize <p>单节点存储空间，GB为单位，最低100GB</p>
     */
    public Long getStorageSize() {
        return this.StorageSize;
    }

    /**
     * Set <p>单节点存储空间，GB为单位，最低100GB</p>
     * @param StorageSize <p>单节点存储空间，GB为单位，最低100GB</p>
     */
    public void setStorageSize(Long StorageSize) {
        this.StorageSize = StorageSize;
    }

    /**
     * Get <p>节点部署的可用区域ID列表，如广州一区，则是100001，具体可查询腾讯云官网</p> 
     * @return ZoneIds <p>节点部署的可用区域ID列表，如广州一区，则是100001，具体可查询腾讯云官网</p>
     */
    public String [] getZoneIds() {
        return this.ZoneIds;
    }

    /**
     * Set <p>节点部署的可用区域ID列表，如广州一区，则是100001，具体可查询腾讯云官网</p>
     * @param ZoneIds <p>节点部署的可用区域ID列表，如广州一区，则是100001，具体可查询腾讯云官网</p>
     */
    public void setZoneIds(String [] ZoneIds) {
        this.ZoneIds = ZoneIds;
    }

    /**
     * Get <p>通用集群规格标识，新购通用集群时必填，从 <a href="https://cloud.tencent.com/document/api/1179/127066">DescribeRocketMQGeneralSKUs</a> 接口返回的 <a href="https://cloud.tencent.com/document/api/1179/46089#GeneralSKU">GeneralSKU</a> 字段获取。</p> 
     * @return GeneralSkuCode <p>通用集群规格标识，新购通用集群时必填，从 <a href="https://cloud.tencent.com/document/api/1179/127066">DescribeRocketMQGeneralSKUs</a> 接口返回的 <a href="https://cloud.tencent.com/document/api/1179/46089#GeneralSKU">GeneralSKU</a> 字段获取。</p>
     */
    public String getGeneralSkuCode() {
        return this.GeneralSkuCode;
    }

    /**
     * Set <p>通用集群规格标识，新购通用集群时必填，从 <a href="https://cloud.tencent.com/document/api/1179/127066">DescribeRocketMQGeneralSKUs</a> 接口返回的 <a href="https://cloud.tencent.com/document/api/1179/46089#GeneralSKU">GeneralSKU</a> 字段获取。</p>
     * @param GeneralSkuCode <p>通用集群规格标识，新购通用集群时必填，从 <a href="https://cloud.tencent.com/document/api/1179/127066">DescribeRocketMQGeneralSKUs</a> 接口返回的 <a href="https://cloud.tencent.com/document/api/1179/46089#GeneralSKU">GeneralSKU</a> 字段获取。</p>
     */
    public void setGeneralSkuCode(String GeneralSkuCode) {
        this.GeneralSkuCode = GeneralSkuCode;
    }

    /**
     * Get <p>节点数量，创建专享集群时必填</p> 
     * @return NodeCount <p>节点数量，创建专享集群时必填</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>节点数量，创建专享集群时必填</p>
     * @param NodeCount <p>节点数量，创建专享集群时必填</p>
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get <p>是否开启公网</p> 
     * @return EnablePublic <p>是否开启公网</p>
     */
    public Boolean getEnablePublic() {
        return this.EnablePublic;
    }

    /**
     * Set <p>是否开启公网</p>
     * @param EnablePublic <p>是否开启公网</p>
     */
    public void setEnablePublic(Boolean EnablePublic) {
        this.EnablePublic = EnablePublic;
    }

    /**
     * Get <p>公网带宽，在开启公网情况下为必传字段</p> 
     * @return Bandwidth <p>公网带宽，在开启公网情况下为必传字段</p>
     */
    public Long getBandwidth() {
        return this.Bandwidth;
    }

    /**
     * Set <p>公网带宽，在开启公网情况下为必传字段</p>
     * @param Bandwidth <p>公网带宽，在开启公网情况下为必传字段</p>
     */
    public void setBandwidth(Long Bandwidth) {
        this.Bandwidth = Bandwidth;
    }

    /**
     * Get <p>公网白名单</p> 
     * @return IpRules <p>公网白名单</p>
     */
    public PublicAccessRule [] getIpRules() {
        return this.IpRules;
    }

    /**
     * Set <p>公网白名单</p>
     * @param IpRules <p>公网白名单</p>
     */
    public void setIpRules(PublicAccessRule [] IpRules) {
        this.IpRules = IpRules;
    }

    /**
     * Get <p>公网是否按流量计费</p> 
     * @return BillingFlow <p>公网是否按流量计费</p>
     */
    public Boolean getBillingFlow() {
        return this.BillingFlow;
    }

    /**
     * Set <p>公网是否按流量计费</p>
     * @param BillingFlow <p>公网是否按流量计费</p>
     */
    public void setBillingFlow(Boolean BillingFlow) {
        this.BillingFlow = BillingFlow;
    }

    /**
     * Get <p>最大topic数量</p> 
     * @return MaxTopicNum <p>最大topic数量</p>
     */
    public Long getMaxTopicNum() {
        return this.MaxTopicNum;
    }

    /**
     * Set <p>最大topic数量</p>
     * @param MaxTopicNum <p>最大topic数量</p>
     */
    public void setMaxTopicNum(Long MaxTopicNum) {
        this.MaxTopicNum = MaxTopicNum;
    }

    /**
     * Get <p>计费模式</p><p>枚举值：</p><ul><li>POSTPAID： 后付费</li><li>PREPAID： 预付费</li></ul> 
     * @return PayMode <p>计费模式</p><p>枚举值：</p><ul><li>POSTPAID： 后付费</li><li>PREPAID： 预付费</li></ul>
     */
    public String getPayMode() {
        return this.PayMode;
    }

    /**
     * Set <p>计费模式</p><p>枚举值：</p><ul><li>POSTPAID： 后付费</li><li>PREPAID： 预付费</li></ul>
     * @param PayMode <p>计费模式</p><p>枚举值：</p><ul><li>POSTPAID： 后付费</li><li>PREPAID： 预付费</li></ul>
     */
    public void setPayMode(String PayMode) {
        this.PayMode = PayMode;
    }

    /**
     * Get <p>购买时长，月为单位</p> 
     * @return TimeSpan <p>购买时长，月为单位</p>
     */
    public Long getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set <p>购买时长，月为单位</p>
     * @param TimeSpan <p>购买时长，月为单位</p>
     */
    public void setTimeSpan(Long TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get <p>是否自动续费</p> 
     * @return RenewFlag <p>是否自动续费</p>
     */
    public Long getRenewFlag() {
        return this.RenewFlag;
    }

    /**
     * Set <p>是否自动续费</p>
     * @param RenewFlag <p>是否自动续费</p>
     */
    public void setRenewFlag(Long RenewFlag) {
        this.RenewFlag = RenewFlag;
    }

    /**
     * Get <p>标签</p> 
     * @return Tags <p>标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签</p>
     * @param Tags <p>标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>是否用于迁移上云，默认为false</p> 
     * @return SupportsMigrateToCloud <p>是否用于迁移上云，默认为false</p>
     * @deprecated
     */
    @Deprecated
    public Boolean getSupportsMigrateToCloud() {
        return this.SupportsMigrateToCloud;
    }

    /**
     * Set <p>是否用于迁移上云，默认为false</p>
     * @param SupportsMigrateToCloud <p>是否用于迁移上云，默认为false</p>
     * @deprecated
     */
    @Deprecated
    public void setSupportsMigrateToCloud(Boolean SupportsMigrateToCloud) {
        this.SupportsMigrateToCloud = SupportsMigrateToCloud;
    }

    public CreateRocketMQVipInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateRocketMQVipInstanceRequest(CreateRocketMQVipInstanceRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.VpcInfo != null) {
            this.VpcInfo = new RocketMQVpcInfo(source.VpcInfo);
        }
        if (source.Spec != null) {
            this.Spec = new String(source.Spec);
        }
        if (source.StorageSize != null) {
            this.StorageSize = new Long(source.StorageSize);
        }
        if (source.ZoneIds != null) {
            this.ZoneIds = new String[source.ZoneIds.length];
            for (int i = 0; i < source.ZoneIds.length; i++) {
                this.ZoneIds[i] = new String(source.ZoneIds[i]);
            }
        }
        if (source.GeneralSkuCode != null) {
            this.GeneralSkuCode = new String(source.GeneralSkuCode);
        }
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
        if (source.EnablePublic != null) {
            this.EnablePublic = new Boolean(source.EnablePublic);
        }
        if (source.Bandwidth != null) {
            this.Bandwidth = new Long(source.Bandwidth);
        }
        if (source.IpRules != null) {
            this.IpRules = new PublicAccessRule[source.IpRules.length];
            for (int i = 0; i < source.IpRules.length; i++) {
                this.IpRules[i] = new PublicAccessRule(source.IpRules[i]);
            }
        }
        if (source.BillingFlow != null) {
            this.BillingFlow = new Boolean(source.BillingFlow);
        }
        if (source.MaxTopicNum != null) {
            this.MaxTopicNum = new Long(source.MaxTopicNum);
        }
        if (source.PayMode != null) {
            this.PayMode = new String(source.PayMode);
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new Long(source.TimeSpan);
        }
        if (source.RenewFlag != null) {
            this.RenewFlag = new Long(source.RenewFlag);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.SupportsMigrateToCloud != null) {
            this.SupportsMigrateToCloud = new Boolean(source.SupportsMigrateToCloud);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "VpcInfo.", this.VpcInfo);
        this.setParamSimple(map, prefix + "Spec", this.Spec);
        this.setParamSimple(map, prefix + "StorageSize", this.StorageSize);
        this.setParamArraySimple(map, prefix + "ZoneIds.", this.ZoneIds);
        this.setParamSimple(map, prefix + "GeneralSkuCode", this.GeneralSkuCode);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamSimple(map, prefix + "EnablePublic", this.EnablePublic);
        this.setParamSimple(map, prefix + "Bandwidth", this.Bandwidth);
        this.setParamArrayObj(map, prefix + "IpRules.", this.IpRules);
        this.setParamSimple(map, prefix + "BillingFlow", this.BillingFlow);
        this.setParamSimple(map, prefix + "MaxTopicNum", this.MaxTopicNum);
        this.setParamSimple(map, prefix + "PayMode", this.PayMode);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "RenewFlag", this.RenewFlag);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "SupportsMigrateToCloud", this.SupportsMigrateToCloud);

    }
}

