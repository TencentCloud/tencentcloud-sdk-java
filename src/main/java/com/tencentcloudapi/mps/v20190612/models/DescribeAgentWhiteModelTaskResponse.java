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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAgentWhiteModelTaskResponse extends AbstractModel {

    /**
    * <p>任务当前状态。 </p><p>枚举值：</p><ul><li>processing： 执行中</li><li>success： 成功</li><li>failed： 失败</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>当任务状态为 FAILED 时，返回失败信息。</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>视频产物的 URL 地址</p>
    */
    @SerializedName("VideoUrl")
    @Expose
    private String VideoUrl;

    /**
    * <p>Blender 工程产物的 URL 地址。</p>
    */
    @SerializedName("BlenderUrl")
    @Expose
    private String BlenderUrl;

    /**
    * <p>简报产物的 URL 地址。</p>
    */
    @SerializedName("BriefUrl")
    @Expose
    private String BriefUrl;

    /**
    * <p>用量汇总；未记账时为空。</p>
    */
    @SerializedName("Usage")
    @Expose
    private WhiteModelUsage Usage;

    /**
    * <p>渲染时长。</p><p>单位：秒</p>
    */
    @SerializedName("RenderDuration")
    @Expose
    private Long RenderDuration;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>任务当前状态。 </p><p>枚举值：</p><ul><li>processing： 执行中</li><li>success： 成功</li><li>failed： 失败</li></ul> 
     * @return Status <p>任务当前状态。 </p><p>枚举值：</p><ul><li>processing： 执行中</li><li>success： 成功</li><li>failed： 失败</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>任务当前状态。 </p><p>枚举值：</p><ul><li>processing： 执行中</li><li>success： 成功</li><li>failed： 失败</li></ul>
     * @param Status <p>任务当前状态。 </p><p>枚举值：</p><ul><li>processing： 执行中</li><li>success： 成功</li><li>failed： 失败</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>当任务状态为 FAILED 时，返回失败信息。</p> 
     * @return ErrorMessage <p>当任务状态为 FAILED 时，返回失败信息。</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>当任务状态为 FAILED 时，返回失败信息。</p>
     * @param ErrorMessage <p>当任务状态为 FAILED 时，返回失败信息。</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>视频产物的 URL 地址</p> 
     * @return VideoUrl <p>视频产物的 URL 地址</p>
     */
    public String getVideoUrl() {
        return this.VideoUrl;
    }

    /**
     * Set <p>视频产物的 URL 地址</p>
     * @param VideoUrl <p>视频产物的 URL 地址</p>
     */
    public void setVideoUrl(String VideoUrl) {
        this.VideoUrl = VideoUrl;
    }

    /**
     * Get <p>Blender 工程产物的 URL 地址。</p> 
     * @return BlenderUrl <p>Blender 工程产物的 URL 地址。</p>
     */
    public String getBlenderUrl() {
        return this.BlenderUrl;
    }

    /**
     * Set <p>Blender 工程产物的 URL 地址。</p>
     * @param BlenderUrl <p>Blender 工程产物的 URL 地址。</p>
     */
    public void setBlenderUrl(String BlenderUrl) {
        this.BlenderUrl = BlenderUrl;
    }

    /**
     * Get <p>简报产物的 URL 地址。</p> 
     * @return BriefUrl <p>简报产物的 URL 地址。</p>
     */
    public String getBriefUrl() {
        return this.BriefUrl;
    }

    /**
     * Set <p>简报产物的 URL 地址。</p>
     * @param BriefUrl <p>简报产物的 URL 地址。</p>
     */
    public void setBriefUrl(String BriefUrl) {
        this.BriefUrl = BriefUrl;
    }

    /**
     * Get <p>用量汇总；未记账时为空。</p> 
     * @return Usage <p>用量汇总；未记账时为空。</p>
     */
    public WhiteModelUsage getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>用量汇总；未记账时为空。</p>
     * @param Usage <p>用量汇总；未记账时为空。</p>
     */
    public void setUsage(WhiteModelUsage Usage) {
        this.Usage = Usage;
    }

    /**
     * Get <p>渲染时长。</p><p>单位：秒</p> 
     * @return RenderDuration <p>渲染时长。</p><p>单位：秒</p>
     */
    public Long getRenderDuration() {
        return this.RenderDuration;
    }

    /**
     * Set <p>渲染时长。</p><p>单位：秒</p>
     * @param RenderDuration <p>渲染时长。</p><p>单位：秒</p>
     */
    public void setRenderDuration(Long RenderDuration) {
        this.RenderDuration = RenderDuration;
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

    public DescribeAgentWhiteModelTaskResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentWhiteModelTaskResponse(DescribeAgentWhiteModelTaskResponse source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.VideoUrl != null) {
            this.VideoUrl = new String(source.VideoUrl);
        }
        if (source.BlenderUrl != null) {
            this.BlenderUrl = new String(source.BlenderUrl);
        }
        if (source.BriefUrl != null) {
            this.BriefUrl = new String(source.BriefUrl);
        }
        if (source.Usage != null) {
            this.Usage = new WhiteModelUsage(source.Usage);
        }
        if (source.RenderDuration != null) {
            this.RenderDuration = new Long(source.RenderDuration);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamSimple(map, prefix + "VideoUrl", this.VideoUrl);
        this.setParamSimple(map, prefix + "BlenderUrl", this.BlenderUrl);
        this.setParamSimple(map, prefix + "BriefUrl", this.BriefUrl);
        this.setParamObj(map, prefix + "Usage.", this.Usage);
        this.setParamSimple(map, prefix + "RenderDuration", this.RenderDuration);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

