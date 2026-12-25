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

public class AsyncTaskResizeDetails extends AbstractModel {

    /**
    * <p>是否保留进程内存。当前仅支持 false，恢复后需重新启动业务进程。</p>
    */
    @SerializedName("PreserveMemory")
    @Expose
    private Boolean PreserveMemory;

    /**
    * <p>本次变配前的主容器规格。</p>
    */
    @SerializedName("SourceResources")
    @Expose
    private ResizeResources SourceResources;

    /**
    * <p>本次变配请求指定的主容器目标规格。</p>
    */
    @SerializedName("TargetResources")
    @Expose
    private ResizeResources TargetResources;

    /**
     * Get <p>是否保留进程内存。当前仅支持 false，恢复后需重新启动业务进程。</p> 
     * @return PreserveMemory <p>是否保留进程内存。当前仅支持 false，恢复后需重新启动业务进程。</p>
     */
    public Boolean getPreserveMemory() {
        return this.PreserveMemory;
    }

    /**
     * Set <p>是否保留进程内存。当前仅支持 false，恢复后需重新启动业务进程。</p>
     * @param PreserveMemory <p>是否保留进程内存。当前仅支持 false，恢复后需重新启动业务进程。</p>
     */
    public void setPreserveMemory(Boolean PreserveMemory) {
        this.PreserveMemory = PreserveMemory;
    }

    /**
     * Get <p>本次变配前的主容器规格。</p> 
     * @return SourceResources <p>本次变配前的主容器规格。</p>
     */
    public ResizeResources getSourceResources() {
        return this.SourceResources;
    }

    /**
     * Set <p>本次变配前的主容器规格。</p>
     * @param SourceResources <p>本次变配前的主容器规格。</p>
     */
    public void setSourceResources(ResizeResources SourceResources) {
        this.SourceResources = SourceResources;
    }

    /**
     * Get <p>本次变配请求指定的主容器目标规格。</p> 
     * @return TargetResources <p>本次变配请求指定的主容器目标规格。</p>
     */
    public ResizeResources getTargetResources() {
        return this.TargetResources;
    }

    /**
     * Set <p>本次变配请求指定的主容器目标规格。</p>
     * @param TargetResources <p>本次变配请求指定的主容器目标规格。</p>
     */
    public void setTargetResources(ResizeResources TargetResources) {
        this.TargetResources = TargetResources;
    }

    public AsyncTaskResizeDetails() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AsyncTaskResizeDetails(AsyncTaskResizeDetails source) {
        if (source.PreserveMemory != null) {
            this.PreserveMemory = new Boolean(source.PreserveMemory);
        }
        if (source.SourceResources != null) {
            this.SourceResources = new ResizeResources(source.SourceResources);
        }
        if (source.TargetResources != null) {
            this.TargetResources = new ResizeResources(source.TargetResources);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PreserveMemory", this.PreserveMemory);
        this.setParamObj(map, prefix + "SourceResources.", this.SourceResources);
        this.setParamObj(map, prefix + "TargetResources.", this.TargetResources);

    }
}

