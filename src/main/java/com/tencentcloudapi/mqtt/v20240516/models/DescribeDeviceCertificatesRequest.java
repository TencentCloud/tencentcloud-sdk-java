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
package com.tencentcloudapi.mqtt.v20240516.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDeviceCertificatesRequest extends AbstractModel {

    /**
    * <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>支持搜索参数<br>ClientId：客户端id，根据实际业务使用获取<br>CaSn：所属的CA证书ID号 可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">查询集群CA证书列表</a> 或者实际业务使用获取<br>DeviceCertificateSn：设备证书ID号 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>DeviceCertificateCn：设备证书CN 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>OrganizationalUnit：证书OU<br>NotAfterEnd：过期时间小于等于指定时间的证书<br>NotAfterStart：过期时间大于等于指定时间的证书<br>Status：设备证书状态     ACTIVE（激活）； INACTIVE（未激活）REVOKED（吊销）；PENDING_ACTIVATION（注册待激活）</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>分页limit，默认20，最大100</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页偏移量，默认0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>排序规则<br>    CREATE_TIME_DESC, 创建时间降序<br>    CREATE_TIME_ASC,创建时间升序<br>    UPDATE_TIME_DESC,更新时间降序<br>    UPDATE_TIME_ASC,更新时间升序</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
     * Get <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p> 
     * @return InstanceId <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     * @param InstanceId <p>腾讯云MQTT实例ID，从 <a href="https://cloud.tencent.com/document/api/1778/111029">DescribeInstanceList</a>接口或控制台获得。</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>支持搜索参数<br>ClientId：客户端id，根据实际业务使用获取<br>CaSn：所属的CA证书ID号 可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">查询集群CA证书列表</a> 或者实际业务使用获取<br>DeviceCertificateSn：设备证书ID号 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>DeviceCertificateCn：设备证书CN 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>OrganizationalUnit：证书OU<br>NotAfterEnd：过期时间小于等于指定时间的证书<br>NotAfterStart：过期时间大于等于指定时间的证书<br>Status：设备证书状态     ACTIVE（激活）； INACTIVE（未激活）REVOKED（吊销）；PENDING_ACTIVATION（注册待激活）</p> 
     * @return Filters <p>支持搜索参数<br>ClientId：客户端id，根据实际业务使用获取<br>CaSn：所属的CA证书ID号 可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">查询集群CA证书列表</a> 或者实际业务使用获取<br>DeviceCertificateSn：设备证书ID号 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>DeviceCertificateCn：设备证书CN 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>OrganizationalUnit：证书OU<br>NotAfterEnd：过期时间小于等于指定时间的证书<br>NotAfterStart：过期时间大于等于指定时间的证书<br>Status：设备证书状态     ACTIVE（激活）； INACTIVE（未激活）REVOKED（吊销）；PENDING_ACTIVATION（注册待激活）</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>支持搜索参数<br>ClientId：客户端id，根据实际业务使用获取<br>CaSn：所属的CA证书ID号 可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">查询集群CA证书列表</a> 或者实际业务使用获取<br>DeviceCertificateSn：设备证书ID号 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>DeviceCertificateCn：设备证书CN 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>OrganizationalUnit：证书OU<br>NotAfterEnd：过期时间小于等于指定时间的证书<br>NotAfterStart：过期时间大于等于指定时间的证书<br>Status：设备证书状态     ACTIVE（激活）； INACTIVE（未激活）REVOKED（吊销）；PENDING_ACTIVATION（注册待激活）</p>
     * @param Filters <p>支持搜索参数<br>ClientId：客户端id，根据实际业务使用获取<br>CaSn：所属的CA证书ID号 可以从 <a href="https://cloud.tencent.com/document/api/1778/116206">查询集群CA证书列表</a> 或者实际业务使用获取<br>DeviceCertificateSn：设备证书ID号 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>DeviceCertificateCn：设备证书CN 可从<a href="https://cloud.tencent.com/document/api/1778/113748">查询设备证书详情</a> 获取<br>OrganizationalUnit：证书OU<br>NotAfterEnd：过期时间小于等于指定时间的证书<br>NotAfterStart：过期时间大于等于指定时间的证书<br>Status：设备证书状态     ACTIVE（激活）； INACTIVE（未激活）REVOKED（吊销）；PENDING_ACTIVATION（注册待激活）</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>分页limit，默认20，最大100</p> 
     * @return Limit <p>分页limit，默认20，最大100</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页limit，默认20，最大100</p>
     * @param Limit <p>分页limit，默认20，最大100</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页偏移量，默认0</p> 
     * @return Offset <p>分页偏移量，默认0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，默认0</p>
     * @param Offset <p>分页偏移量，默认0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>排序规则<br>    CREATE_TIME_DESC, 创建时间降序<br>    CREATE_TIME_ASC,创建时间升序<br>    UPDATE_TIME_DESC,更新时间降序<br>    UPDATE_TIME_ASC,更新时间升序</p> 
     * @return OrderBy <p>排序规则<br>    CREATE_TIME_DESC, 创建时间降序<br>    CREATE_TIME_ASC,创建时间升序<br>    UPDATE_TIME_DESC,更新时间降序<br>    UPDATE_TIME_ASC,更新时间升序</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>排序规则<br>    CREATE_TIME_DESC, 创建时间降序<br>    CREATE_TIME_ASC,创建时间升序<br>    UPDATE_TIME_DESC,更新时间降序<br>    UPDATE_TIME_ASC,更新时间升序</p>
     * @param OrderBy <p>排序规则<br>    CREATE_TIME_DESC, 创建时间降序<br>    CREATE_TIME_ASC,创建时间升序<br>    UPDATE_TIME_DESC,更新时间降序<br>    UPDATE_TIME_ASC,更新时间升序</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    public DescribeDeviceCertificatesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDeviceCertificatesRequest(DescribeDeviceCertificatesRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String(source.OrderBy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);

    }
}

