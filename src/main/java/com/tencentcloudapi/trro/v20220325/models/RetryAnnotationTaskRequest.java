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
package com.tencentcloudapi.trro.v20220325.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RetryAnnotationTaskRequest extends AbstractModel {

    /**
    * <p>处理项 ID</p><p>取值参考：</p><ul><li><a href="https://cloud.tencent.com/document/api/1584/137347">CreateVideoAnnotationJob</a></li><li><a href="https://cloud.tencent.com/document/api/1584/137348">CreateBatchVideoAnnotationJob</a></li></ul><p>仅超时（3）或异常（4）状态可重试</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
     * Get <p>处理项 ID</p><p>取值参考：</p><ul><li><a href="https://cloud.tencent.com/document/api/1584/137347">CreateVideoAnnotationJob</a></li><li><a href="https://cloud.tencent.com/document/api/1584/137348">CreateBatchVideoAnnotationJob</a></li></ul><p>仅超时（3）或异常（4）状态可重试</p> 
     * @return TaskId <p>处理项 ID</p><p>取值参考：</p><ul><li><a href="https://cloud.tencent.com/document/api/1584/137347">CreateVideoAnnotationJob</a></li><li><a href="https://cloud.tencent.com/document/api/1584/137348">CreateBatchVideoAnnotationJob</a></li></ul><p>仅超时（3）或异常（4）状态可重试</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>处理项 ID</p><p>取值参考：</p><ul><li><a href="https://cloud.tencent.com/document/api/1584/137347">CreateVideoAnnotationJob</a></li><li><a href="https://cloud.tencent.com/document/api/1584/137348">CreateBatchVideoAnnotationJob</a></li></ul><p>仅超时（3）或异常（4）状态可重试</p>
     * @param TaskId <p>处理项 ID</p><p>取值参考：</p><ul><li><a href="https://cloud.tencent.com/document/api/1584/137347">CreateVideoAnnotationJob</a></li><li><a href="https://cloud.tencent.com/document/api/1584/137348">CreateBatchVideoAnnotationJob</a></li></ul><p>仅超时（3）或异常（4）状态可重试</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    public RetryAnnotationTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RetryAnnotationTaskRequest(RetryAnnotationTaskRequest source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);

    }
}

