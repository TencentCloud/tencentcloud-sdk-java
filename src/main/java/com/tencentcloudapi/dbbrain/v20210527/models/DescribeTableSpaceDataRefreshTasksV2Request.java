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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeTableSpaceDataRefreshTasksV2Request extends AbstractModel {

    /**
    * <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
    */
    @SerializedName("Product")
    @Expose
    private String Product;

    /**
    * <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>实例 ID，可选；为空时按用户维度查询。</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>AsyncRequestIds（字段详细说明待补充）</p>
    */
    @SerializedName("AsyncRequestIds")
    @Expose
    private Long [] AsyncRequestIds;

    /**
    * <p>TaskStatuses（字段详细说明待补充）</p>
    */
    @SerializedName("TaskStatuses")
    @Expose
    private String [] TaskStatuses;

    /**
    * <p>任务创建时间起始（含），格式 yyyy-MM-dd HH:mm:ss。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>任务创建时间结束（含），格式 yyyy-MM-dd HH:mm:ss。</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>默认 CreateTime。</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
    * <p>默认 DESC。</p>
    */
    @SerializedName("OrderDirection")
    @Expose
    private String OrderDirection;

    /**
    * <p>查询开始位置（偏移量），默认 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>列表查询数量，默认 10。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p> 
     * @return Product <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     */
    public String getProduct() {
        return this.Product;
    }

    /**
     * Set <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     * @param Product <p>服务产品类型，mysql, cynosdb, dcdb, mariadb, postgres, mongodb, tdstore, sqlserver</p>
     */
    public void setProduct(String Product) {
        this.Product = Product;
    }

    /**
     * Get <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p> 
     * @return ClusterId <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     * @param ClusterId <p>集群 ID（dcdb 产品场景使用，与 InstanceId 二选一）。</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>实例 ID，可选；为空时按用户维度查询。</p> 
     * @return InstanceId <p>实例 ID，可选；为空时按用户维度查询。</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例 ID，可选；为空时按用户维度查询。</p>
     * @param InstanceId <p>实例 ID，可选；为空时按用户维度查询。</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>AsyncRequestIds（字段详细说明待补充）</p> 
     * @return AsyncRequestIds <p>AsyncRequestIds（字段详细说明待补充）</p>
     */
    public Long [] getAsyncRequestIds() {
        return this.AsyncRequestIds;
    }

    /**
     * Set <p>AsyncRequestIds（字段详细说明待补充）</p>
     * @param AsyncRequestIds <p>AsyncRequestIds（字段详细说明待补充）</p>
     */
    public void setAsyncRequestIds(Long [] AsyncRequestIds) {
        this.AsyncRequestIds = AsyncRequestIds;
    }

    /**
     * Get <p>TaskStatuses（字段详细说明待补充）</p> 
     * @return TaskStatuses <p>TaskStatuses（字段详细说明待补充）</p>
     */
    public String [] getTaskStatuses() {
        return this.TaskStatuses;
    }

    /**
     * Set <p>TaskStatuses（字段详细说明待补充）</p>
     * @param TaskStatuses <p>TaskStatuses（字段详细说明待补充）</p>
     */
    public void setTaskStatuses(String [] TaskStatuses) {
        this.TaskStatuses = TaskStatuses;
    }

    /**
     * Get <p>任务创建时间起始（含），格式 yyyy-MM-dd HH:mm:ss。</p> 
     * @return StartTime <p>任务创建时间起始（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>任务创建时间起始（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     * @param StartTime <p>任务创建时间起始（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>任务创建时间结束（含），格式 yyyy-MM-dd HH:mm:ss。</p> 
     * @return EndTime <p>任务创建时间结束（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>任务创建时间结束（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     * @param EndTime <p>任务创建时间结束（含），格式 yyyy-MM-dd HH:mm:ss。</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>默认 CreateTime。</p> 
     * @return OrderBy <p>默认 CreateTime。</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>默认 CreateTime。</p>
     * @param OrderBy <p>默认 CreateTime。</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>默认 DESC。</p> 
     * @return OrderDirection <p>默认 DESC。</p>
     */
    public String getOrderDirection() {
        return this.OrderDirection;
    }

    /**
     * Set <p>默认 DESC。</p>
     * @param OrderDirection <p>默认 DESC。</p>
     */
    public void setOrderDirection(String OrderDirection) {
        this.OrderDirection = OrderDirection;
    }

    /**
     * Get <p>查询开始位置（偏移量），默认 0。</p> 
     * @return Offset <p>查询开始位置（偏移量），默认 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>查询开始位置（偏移量），默认 0。</p>
     * @param Offset <p>查询开始位置（偏移量），默认 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>列表查询数量，默认 10。</p> 
     * @return Limit <p>列表查询数量，默认 10。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>列表查询数量，默认 10。</p>
     * @param Limit <p>列表查询数量，默认 10。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeTableSpaceDataRefreshTasksV2Request() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeTableSpaceDataRefreshTasksV2Request(DescribeTableSpaceDataRefreshTasksV2Request source) {
        if (source.Product != null) {
            this.Product = new String(source.Product);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.AsyncRequestIds != null) {
            this.AsyncRequestIds = new Long[source.AsyncRequestIds.length];
            for (int i = 0; i < source.AsyncRequestIds.length; i++) {
                this.AsyncRequestIds[i] = new Long(source.AsyncRequestIds[i]);
            }
        }
        if (source.TaskStatuses != null) {
            this.TaskStatuses = new String[source.TaskStatuses.length];
            for (int i = 0; i < source.TaskStatuses.length; i++) {
                this.TaskStatuses[i] = new String(source.TaskStatuses[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String(source.OrderBy);
        }
        if (source.OrderDirection != null) {
            this.OrderDirection = new String(source.OrderDirection);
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
        this.setParamSimple(map, prefix + "Product", this.Product);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamArraySimple(map, prefix + "AsyncRequestIds.", this.AsyncRequestIds);
        this.setParamArraySimple(map, prefix + "TaskStatuses.", this.TaskStatuses);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);
        this.setParamSimple(map, prefix + "OrderDirection", this.OrderDirection);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

