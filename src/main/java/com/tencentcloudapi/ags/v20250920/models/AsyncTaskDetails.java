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

public class AsyncTaskDetails extends AbstractModel {

    /**
    * <p>沙箱实例变配任务详情，包含原规格、目标规格及是否保留内存。</p>
    */
    @SerializedName("Resize")
    @Expose
    private AsyncTaskResizeDetails Resize;

    /**
     * Get <p>沙箱实例变配任务详情，包含原规格、目标规格及是否保留内存。</p> 
     * @return Resize <p>沙箱实例变配任务详情，包含原规格、目标规格及是否保留内存。</p>
     */
    public AsyncTaskResizeDetails getResize() {
        return this.Resize;
    }

    /**
     * Set <p>沙箱实例变配任务详情，包含原规格、目标规格及是否保留内存。</p>
     * @param Resize <p>沙箱实例变配任务详情，包含原规格、目标规格及是否保留内存。</p>
     */
    public void setResize(AsyncTaskResizeDetails Resize) {
        this.Resize = Resize;
    }

    public AsyncTaskDetails() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AsyncTaskDetails(AsyncTaskDetails source) {
        if (source.Resize != null) {
            this.Resize = new AsyncTaskResizeDetails(source.Resize);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Resize.", this.Resize);

    }
}

