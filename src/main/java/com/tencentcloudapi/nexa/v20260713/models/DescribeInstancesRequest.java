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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeInstancesRequest extends AbstractModel {

    /**
    * <p>实例ID筛选，按包含关系模糊匹配，可只传实例ID的一部分，如传 tdsqlnexa 可匹配全部实例；不传时不做该条件过滤</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>实例名称筛选，按包含关系模糊匹配，不区分大小写；不传时不做该条件过滤</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>状态筛选，精确匹配。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁。传入枚举外的值返回 InvalidParameterValue.Status。不传时默认排除已销毁（destroyed）的实例</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>排序字段，区分大小写，默认值：id。取值：id-实例主键、create_time-创建时间、update_time-更新时间、instance_name-实例名称、instance_id-实例ID、status-实例状态。传入白名单外的值返回 InvalidParameterValue.OrderBy。按非唯一字段排序时会自动追加 id 作为次级排序键，保证分页结果稳定</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
    * <p>排序方向，默认值：DESC。取值：ASC-正序、DESC-倒序。传入其他值返回 InvalidParameterValue</p>
    */
    @SerializedName("OrderType")
    @Expose
    private String OrderType;

    /**
    * <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，需与 Limit 配合使用。默认值：0</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>单次返回的记录数。取值范围：1-100，默认值：10，超出范围返回 InvalidParameterValue</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>实例ID筛选，按包含关系模糊匹配，可只传实例ID的一部分，如传 tdsqlnexa 可匹配全部实例；不传时不做该条件过滤</p> 
     * @return InstanceId <p>实例ID筛选，按包含关系模糊匹配，可只传实例ID的一部分，如传 tdsqlnexa 可匹配全部实例；不传时不做该条件过滤</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID筛选，按包含关系模糊匹配，可只传实例ID的一部分，如传 tdsqlnexa 可匹配全部实例；不传时不做该条件过滤</p>
     * @param InstanceId <p>实例ID筛选，按包含关系模糊匹配，可只传实例ID的一部分，如传 tdsqlnexa 可匹配全部实例；不传时不做该条件过滤</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>实例名称筛选，按包含关系模糊匹配，不区分大小写；不传时不做该条件过滤</p> 
     * @return InstanceName <p>实例名称筛选，按包含关系模糊匹配，不区分大小写；不传时不做该条件过滤</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例名称筛选，按包含关系模糊匹配，不区分大小写；不传时不做该条件过滤</p>
     * @param InstanceName <p>实例名称筛选，按包含关系模糊匹配，不区分大小写；不传时不做该条件过滤</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>状态筛选，精确匹配。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁。传入枚举外的值返回 InvalidParameterValue.Status。不传时默认排除已销毁（destroyed）的实例</p> 
     * @return Status <p>状态筛选，精确匹配。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁。传入枚举外的值返回 InvalidParameterValue.Status。不传时默认排除已销毁（destroyed）的实例</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态筛选，精确匹配。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁。传入枚举外的值返回 InvalidParameterValue.Status。不传时默认排除已销毁（destroyed）的实例</p>
     * @param Status <p>状态筛选，精确匹配。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁。传入枚举外的值返回 InvalidParameterValue.Status。不传时默认排除已销毁（destroyed）的实例</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>排序字段，区分大小写，默认值：id。取值：id-实例主键、create_time-创建时间、update_time-更新时间、instance_name-实例名称、instance_id-实例ID、status-实例状态。传入白名单外的值返回 InvalidParameterValue.OrderBy。按非唯一字段排序时会自动追加 id 作为次级排序键，保证分页结果稳定</p> 
     * @return OrderBy <p>排序字段，区分大小写，默认值：id。取值：id-实例主键、create_time-创建时间、update_time-更新时间、instance_name-实例名称、instance_id-实例ID、status-实例状态。传入白名单外的值返回 InvalidParameterValue.OrderBy。按非唯一字段排序时会自动追加 id 作为次级排序键，保证分页结果稳定</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>排序字段，区分大小写，默认值：id。取值：id-实例主键、create_time-创建时间、update_time-更新时间、instance_name-实例名称、instance_id-实例ID、status-实例状态。传入白名单外的值返回 InvalidParameterValue.OrderBy。按非唯一字段排序时会自动追加 id 作为次级排序键，保证分页结果稳定</p>
     * @param OrderBy <p>排序字段，区分大小写，默认值：id。取值：id-实例主键、create_time-创建时间、update_time-更新时间、instance_name-实例名称、instance_id-实例ID、status-实例状态。传入白名单外的值返回 InvalidParameterValue.OrderBy。按非唯一字段排序时会自动追加 id 作为次级排序键，保证分页结果稳定</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>排序方向，默认值：DESC。取值：ASC-正序、DESC-倒序。传入其他值返回 InvalidParameterValue</p> 
     * @return OrderType <p>排序方向，默认值：DESC。取值：ASC-正序、DESC-倒序。传入其他值返回 InvalidParameterValue</p>
     */
    public String getOrderType() {
        return this.OrderType;
    }

    /**
     * Set <p>排序方向，默认值：DESC。取值：ASC-正序、DESC-倒序。传入其他值返回 InvalidParameterValue</p>
     * @param OrderType <p>排序方向，默认值：DESC。取值：ASC-正序、DESC-倒序。传入其他值返回 InvalidParameterValue</p>
     */
    public void setOrderType(String OrderType) {
        this.OrderType = OrderType;
    }

    /**
     * Get <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，需与 Limit 配合使用。默认值：0</p> 
     * @return Offset <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，需与 Limit 配合使用。默认值：0</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，需与 Limit 配合使用。默认值：0</p>
     * @param Offset <p>分页偏移量，从 0 开始，表示跳过前 N 条记录，需与 Limit 配合使用。默认值：0</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>单次返回的记录数。取值范围：1-100，默认值：10，超出范围返回 InvalidParameterValue</p> 
     * @return Limit <p>单次返回的记录数。取值范围：1-100，默认值：10，超出范围返回 InvalidParameterValue</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>单次返回的记录数。取值范围：1-100，默认值：10，超出范围返回 InvalidParameterValue</p>
     * @param Limit <p>单次返回的记录数。取值范围：1-100，默认值：10，超出范围返回 InvalidParameterValue</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeInstancesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeInstancesRequest(DescribeInstancesRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String(source.OrderBy);
        }
        if (source.OrderType != null) {
            this.OrderType = new String(source.OrderType);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);
        this.setParamSimple(map, prefix + "OrderType", this.OrderType);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

