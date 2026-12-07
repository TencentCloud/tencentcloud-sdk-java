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
package com.tencentcloudapi.dnspod.v20210323.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTXTRecordRequest extends AbstractModel {

    /**
    * <p>域名</p>
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * <p>记录线路</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
    */
    @SerializedName("RecordLine")
    @Expose
    private String RecordLine;

    /**
    * <p>记录值，如 TXT：v=spf1 a mx ~all，IP : 200.200.200.200， CNAME : cname.dnspod.com.， MX : mail.dnspod.com.。</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>域名 ID 。参数 DomainId 优先级比参数 Domain 高，如果传递参数 DomainId 将忽略参数 Domain 。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56172">DescribeDomainList</a></p>
    */
    @SerializedName("DomainId")
    @Expose
    private Long DomainId;

    /**
    * <p>主机记录，如 www，如果不传，默认为 @。</p>
    */
    @SerializedName("SubDomain")
    @Expose
    private String SubDomain;

    /**
    * <p>线路的 ID，比如：10=1。参数RecordLineId优先级高于RecordLine，如果同时传递二者，优先使用RecordLineId参数。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
    */
    @SerializedName("RecordLineId")
    @Expose
    private String RecordLineId;

    /**
    * <p>TTL，范围1-604800（单位：秒），不同套餐域名最小值不同。</p>
    */
    @SerializedName("TTL")
    @Expose
    private Long TTL;

    /**
    * <p>记录初始状态，取值范围为 ENABLE 和 DISABLE 。默认为 ENABLE ，如果传入 DISABLE，解析不会生效，也不会验证负载均衡的限制。</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>记录分组 Id。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/83225">DescribeRecordGroupList</a></p>
    */
    @SerializedName("GroupId")
    @Expose
    private Long GroupId;

    /**
     * Get <p>域名</p> 
     * @return Domain <p>域名</p>
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>域名</p>
     * @param Domain <p>域名</p>
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get <p>记录线路</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p> 
     * @return RecordLine <p>记录线路</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     */
    public String getRecordLine() {
        return this.RecordLine;
    }

    /**
     * Set <p>记录线路</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     * @param RecordLine <p>记录线路</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     */
    public void setRecordLine(String RecordLine) {
        this.RecordLine = RecordLine;
    }

    /**
     * Get <p>记录值，如 TXT：v=spf1 a mx ~all，IP : 200.200.200.200， CNAME : cname.dnspod.com.， MX : mail.dnspod.com.。</p> 
     * @return Value <p>记录值，如 TXT：v=spf1 a mx ~all，IP : 200.200.200.200， CNAME : cname.dnspod.com.， MX : mail.dnspod.com.。</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>记录值，如 TXT：v=spf1 a mx ~all，IP : 200.200.200.200， CNAME : cname.dnspod.com.， MX : mail.dnspod.com.。</p>
     * @param Value <p>记录值，如 TXT：v=spf1 a mx ~all，IP : 200.200.200.200， CNAME : cname.dnspod.com.， MX : mail.dnspod.com.。</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>域名 ID 。参数 DomainId 优先级比参数 Domain 高，如果传递参数 DomainId 将忽略参数 Domain 。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56172">DescribeDomainList</a></p> 
     * @return DomainId <p>域名 ID 。参数 DomainId 优先级比参数 Domain 高，如果传递参数 DomainId 将忽略参数 Domain 。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56172">DescribeDomainList</a></p>
     */
    public Long getDomainId() {
        return this.DomainId;
    }

    /**
     * Set <p>域名 ID 。参数 DomainId 优先级比参数 Domain 高，如果传递参数 DomainId 将忽略参数 Domain 。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56172">DescribeDomainList</a></p>
     * @param DomainId <p>域名 ID 。参数 DomainId 优先级比参数 Domain 高，如果传递参数 DomainId 将忽略参数 Domain 。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56172">DescribeDomainList</a></p>
     */
    public void setDomainId(Long DomainId) {
        this.DomainId = DomainId;
    }

    /**
     * Get <p>主机记录，如 www，如果不传，默认为 @。</p> 
     * @return SubDomain <p>主机记录，如 www，如果不传，默认为 @。</p>
     */
    public String getSubDomain() {
        return this.SubDomain;
    }

    /**
     * Set <p>主机记录，如 www，如果不传，默认为 @。</p>
     * @param SubDomain <p>主机记录，如 www，如果不传，默认为 @。</p>
     */
    public void setSubDomain(String SubDomain) {
        this.SubDomain = SubDomain;
    }

    /**
     * Get <p>线路的 ID，比如：10=1。参数RecordLineId优先级高于RecordLine，如果同时传递二者，优先使用RecordLineId参数。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p> 
     * @return RecordLineId <p>线路的 ID，比如：10=1。参数RecordLineId优先级高于RecordLine，如果同时传递二者，优先使用RecordLineId参数。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     */
    public String getRecordLineId() {
        return this.RecordLineId;
    }

    /**
     * Set <p>线路的 ID，比如：10=1。参数RecordLineId优先级高于RecordLine，如果同时传递二者，优先使用RecordLineId参数。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     * @param RecordLineId <p>线路的 ID，比如：10=1。参数RecordLineId优先级高于RecordLine，如果同时传递二者，优先使用RecordLineId参数。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/56167">DescribeRecordLineList</a></p>
     */
    public void setRecordLineId(String RecordLineId) {
        this.RecordLineId = RecordLineId;
    }

    /**
     * Get <p>TTL，范围1-604800（单位：秒），不同套餐域名最小值不同。</p> 
     * @return TTL <p>TTL，范围1-604800（单位：秒），不同套餐域名最小值不同。</p>
     */
    public Long getTTL() {
        return this.TTL;
    }

    /**
     * Set <p>TTL，范围1-604800（单位：秒），不同套餐域名最小值不同。</p>
     * @param TTL <p>TTL，范围1-604800（单位：秒），不同套餐域名最小值不同。</p>
     */
    public void setTTL(Long TTL) {
        this.TTL = TTL;
    }

    /**
     * Get <p>记录初始状态，取值范围为 ENABLE 和 DISABLE 。默认为 ENABLE ，如果传入 DISABLE，解析不会生效，也不会验证负载均衡的限制。</p> 
     * @return Status <p>记录初始状态，取值范围为 ENABLE 和 DISABLE 。默认为 ENABLE ，如果传入 DISABLE，解析不会生效，也不会验证负载均衡的限制。</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>记录初始状态，取值范围为 ENABLE 和 DISABLE 。默认为 ENABLE ，如果传入 DISABLE，解析不会生效，也不会验证负载均衡的限制。</p>
     * @param Status <p>记录初始状态，取值范围为 ENABLE 和 DISABLE 。默认为 ENABLE ，如果传入 DISABLE，解析不会生效，也不会验证负载均衡的限制。</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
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

    /**
     * Get <p>记录分组 Id。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/83225">DescribeRecordGroupList</a></p> 
     * @return GroupId <p>记录分组 Id。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/83225">DescribeRecordGroupList</a></p>
     */
    public Long getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>记录分组 Id。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/83225">DescribeRecordGroupList</a></p>
     * @param GroupId <p>记录分组 Id。</p><p>取值参考：<a href="https://cloud.tencent.com/document/api/1427/83225">DescribeRecordGroupList</a></p>
     */
    public void setGroupId(Long GroupId) {
        this.GroupId = GroupId;
    }

    public CreateTXTRecordRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTXTRecordRequest(CreateTXTRecordRequest source) {
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.RecordLine != null) {
            this.RecordLine = new String(source.RecordLine);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.DomainId != null) {
            this.DomainId = new Long(source.DomainId);
        }
        if (source.SubDomain != null) {
            this.SubDomain = new String(source.SubDomain);
        }
        if (source.RecordLineId != null) {
            this.RecordLineId = new String(source.RecordLineId);
        }
        if (source.TTL != null) {
            this.TTL = new Long(source.TTL);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.GroupId != null) {
            this.GroupId = new Long(source.GroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "RecordLine", this.RecordLine);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "DomainId", this.DomainId);
        this.setParamSimple(map, prefix + "SubDomain", this.SubDomain);
        this.setParamSimple(map, prefix + "RecordLineId", this.RecordLineId);
        this.setParamSimple(map, prefix + "TTL", this.TTL);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);

    }
}

