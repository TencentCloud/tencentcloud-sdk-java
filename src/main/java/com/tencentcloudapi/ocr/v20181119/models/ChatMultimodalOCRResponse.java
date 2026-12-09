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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ChatMultimodalOCRResponse extends SSEResponseModel {

    /**
    * <p>响应生成时间，Unix 秒级时间戳。</p>
    */
    @SerializedName("Created")
    @Expose
    private Long Created;

    /**
    * <p>响应 ID，与 RequestId 一致。</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>实际使用的模型名称。</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>推理结果列表。当前固定返回 1 条。</p>
    */
    @SerializedName("Choices")
    @Expose
    private Choice [] Choices;

    /**
    * <p>Token 使用统计，用于计费对账。</p>
    */
    @SerializedName("Usage")
    @Expose
    private Usage Usage;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>响应生成时间，Unix 秒级时间戳。</p> 
     * @return Created <p>响应生成时间，Unix 秒级时间戳。</p>
     */
    public Long getCreated() {
        return this.Created;
    }

    /**
     * Set <p>响应生成时间，Unix 秒级时间戳。</p>
     * @param Created <p>响应生成时间，Unix 秒级时间戳。</p>
     */
    public void setCreated(Long Created) {
        this.Created = Created;
    }

    /**
     * Get <p>响应 ID，与 RequestId 一致。</p> 
     * @return Id <p>响应 ID，与 RequestId 一致。</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>响应 ID，与 RequestId 一致。</p>
     * @param Id <p>响应 ID，与 RequestId 一致。</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>实际使用的模型名称。</p> 
     * @return Model <p>实际使用的模型名称。</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>实际使用的模型名称。</p>
     * @param Model <p>实际使用的模型名称。</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>推理结果列表。当前固定返回 1 条。</p> 
     * @return Choices <p>推理结果列表。当前固定返回 1 条。</p>
     */
    public Choice [] getChoices() {
        return this.Choices;
    }

    /**
     * Set <p>推理结果列表。当前固定返回 1 条。</p>
     * @param Choices <p>推理结果列表。当前固定返回 1 条。</p>
     */
    public void setChoices(Choice [] Choices) {
        this.Choices = Choices;
    }

    /**
     * Get <p>Token 使用统计，用于计费对账。</p> 
     * @return Usage <p>Token 使用统计，用于计费对账。</p>
     */
    public Usage getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>Token 使用统计，用于计费对账。</p>
     * @param Usage <p>Token 使用统计，用于计费对账。</p>
     */
    public void setUsage(Usage Usage) {
        this.Usage = Usage;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。本接口为流式响应接口，当请求成功时，RequestId 会被放在 HTTP 响应的 Header "X-TC-RequestId" 中。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public ChatMultimodalOCRResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ChatMultimodalOCRResponse(ChatMultimodalOCRResponse source) {
        if (source.Created != null) {
            this.Created = new Long(source.Created);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Choices != null) {
            this.Choices = new Choice[source.Choices.length];
            for (int i = 0; i < source.Choices.length; i++) {
                this.Choices[i] = new Choice(source.Choices[i]);
            }
        }
        if (source.Usage != null) {
            this.Usage = new Usage(source.Usage);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Created", this.Created);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamArrayObj(map, prefix + "Choices.", this.Choices);
        this.setParamObj(map, prefix + "Usage.", this.Usage);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

