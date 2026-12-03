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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeLLMAPIConnectivityResponse extends AbstractModel {

    /**
    * <p>访问状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>针对Status进一步说明</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>提示内容，前端进一步提示</p>
    */
    @SerializedName("Hint")
    @Expose
    private String Hint;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>访问状态</p> 
     * @return Status <p>访问状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>访问状态</p>
     * @param Status <p>访问状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>针对Status进一步说明</p> 
     * @return Message <p>针对Status进一步说明</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>针对Status进一步说明</p>
     * @param Message <p>针对Status进一步说明</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>提示内容，前端进一步提示</p> 
     * @return Hint <p>提示内容，前端进一步提示</p>
     */
    public String getHint() {
        return this.Hint;
    }

    /**
     * Set <p>提示内容，前端进一步提示</p>
     * @param Hint <p>提示内容，前端进一步提示</p>
     */
    public void setHint(String Hint) {
        this.Hint = Hint;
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

    public DescribeLLMAPIConnectivityResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLLMAPIConnectivityResponse(DescribeLLMAPIConnectivityResponse source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Hint != null) {
            this.Hint = new String(source.Hint);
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
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamSimple(map, prefix + "Hint", this.Hint);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

