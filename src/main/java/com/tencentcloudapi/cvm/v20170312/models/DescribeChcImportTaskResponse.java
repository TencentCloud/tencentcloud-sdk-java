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
package com.tencentcloudapi.cvm.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeChcImportTaskResponse extends AbstractModel {

    /**
    * <p>导入任务状态</p><p>枚举值：</p><ul><li>RUNNING： 导入任务运行中</li><li>SUCCESS： 全部导入成功</li><li>FAILED： 全部导入失败</li><li>PARTIALLY_FAILED： 部分导入失败</li></ul>
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>导入任务详情，SN 维度的结果。如果任务为 RUNNING 状态，此字段值为空数组 []</p>
    */
    @SerializedName("TaskResultSet")
    @Expose
    private ChcImportResult [] TaskResultSet;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>导入任务状态</p><p>枚举值：</p><ul><li>RUNNING： 导入任务运行中</li><li>SUCCESS： 全部导入成功</li><li>FAILED： 全部导入失败</li><li>PARTIALLY_FAILED： 部分导入失败</li></ul> 
     * @return TaskStatus <p>导入任务状态</p><p>枚举值：</p><ul><li>RUNNING： 导入任务运行中</li><li>SUCCESS： 全部导入成功</li><li>FAILED： 全部导入失败</li><li>PARTIALLY_FAILED： 部分导入失败</li></ul>
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>导入任务状态</p><p>枚举值：</p><ul><li>RUNNING： 导入任务运行中</li><li>SUCCESS： 全部导入成功</li><li>FAILED： 全部导入失败</li><li>PARTIALLY_FAILED： 部分导入失败</li></ul>
     * @param TaskStatus <p>导入任务状态</p><p>枚举值：</p><ul><li>RUNNING： 导入任务运行中</li><li>SUCCESS： 全部导入成功</li><li>FAILED： 全部导入失败</li><li>PARTIALLY_FAILED： 部分导入失败</li></ul>
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>导入任务详情，SN 维度的结果。如果任务为 RUNNING 状态，此字段值为空数组 []</p> 
     * @return TaskResultSet <p>导入任务详情，SN 维度的结果。如果任务为 RUNNING 状态，此字段值为空数组 []</p>
     */
    public ChcImportResult [] getTaskResultSet() {
        return this.TaskResultSet;
    }

    /**
     * Set <p>导入任务详情，SN 维度的结果。如果任务为 RUNNING 状态，此字段值为空数组 []</p>
     * @param TaskResultSet <p>导入任务详情，SN 维度的结果。如果任务为 RUNNING 状态，此字段值为空数组 []</p>
     */
    public void setTaskResultSet(ChcImportResult [] TaskResultSet) {
        this.TaskResultSet = TaskResultSet;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeChcImportTaskResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeChcImportTaskResponse(DescribeChcImportTaskResponse source) {
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.TaskResultSet != null) {
            this.TaskResultSet = new ChcImportResult[source.TaskResultSet.length];
            for (int i = 0; i < source.TaskResultSet.length; i++) {
                this.TaskResultSet[i] = new ChcImportResult(source.TaskResultSet[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamArrayObj(map, prefix + "TaskResultSet.", this.TaskResultSet);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

