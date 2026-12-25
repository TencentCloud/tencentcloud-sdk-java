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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AsyncTaskError extends AbstractModel {

    /**
    * <p>任务失败的错误码。FailedOperation.ResizeRolledBack 表示变配失败，实例已回退至原规格。</p>
    */
    @SerializedName("Code")
    @Expose
    private String Code;

    /**
    * <p>任务失败的原因，可结合错误码判断是否需要检查实例状态后再重试。</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
     * Get <p>任务失败的错误码。FailedOperation.ResizeRolledBack 表示变配失败，实例已回退至原规格。</p> 
     * @return Code <p>任务失败的错误码。FailedOperation.ResizeRolledBack 表示变配失败，实例已回退至原规格。</p>
     */
    public String getCode() {
        return this.Code;
    }

    /**
     * Set <p>任务失败的错误码。FailedOperation.ResizeRolledBack 表示变配失败，实例已回退至原规格。</p>
     * @param Code <p>任务失败的错误码。FailedOperation.ResizeRolledBack 表示变配失败，实例已回退至原规格。</p>
     */
    public void setCode(String Code) {
        this.Code = Code;
    }

    /**
     * Get <p>任务失败的原因，可结合错误码判断是否需要检查实例状态后再重试。</p> 
     * @return Message <p>任务失败的原因，可结合错误码判断是否需要检查实例状态后再重试。</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>任务失败的原因，可结合错误码判断是否需要检查实例状态后再重试。</p>
     * @param Message <p>任务失败的原因，可结合错误码判断是否需要检查实例状态后再重试。</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    public AsyncTaskError() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AsyncTaskError(AsyncTaskError source) {
        if (source.Code != null) {
            this.Code = new String(source.Code);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Code", this.Code);
        this.setParamSimple(map, prefix + "Message", this.Message);

    }
}

