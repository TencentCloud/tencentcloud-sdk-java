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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteComputeRsp extends AbstractModel {

    /**
    * 是否存在运行中的任务（强制删除场景下返回）
    */
    @SerializedName("HasRunningTasks")
    @Expose
    private Boolean HasRunningTasks;

    /**
    * 操作是否成功
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get 是否存在运行中的任务（强制删除场景下返回） 
     * @return HasRunningTasks 是否存在运行中的任务（强制删除场景下返回）
     */
    public Boolean getHasRunningTasks() {
        return this.HasRunningTasks;
    }

    /**
     * Set 是否存在运行中的任务（强制删除场景下返回）
     * @param HasRunningTasks 是否存在运行中的任务（强制删除场景下返回）
     */
    public void setHasRunningTasks(Boolean HasRunningTasks) {
        this.HasRunningTasks = HasRunningTasks;
    }

    /**
     * Get 操作是否成功 
     * @return Status 操作是否成功
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set 操作是否成功
     * @param Status 操作是否成功
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteComputeRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteComputeRsp(DeleteComputeRsp source) {
        if (source.HasRunningTasks != null) {
            this.HasRunningTasks = new Boolean(source.HasRunningTasks);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "HasRunningTasks", this.HasRunningTasks);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

