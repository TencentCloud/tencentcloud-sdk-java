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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCWPMachineVersionStatisticsResponse extends AbstractModel {

    /**
    * <p>基础版主机数</p>
    */
    @SerializedName("BasicVersionNum")
    @Expose
    private Long BasicVersionNum;

    /**
    * <p>专业版主机数</p>
    */
    @SerializedName("ProVersionNum")
    @Expose
    private Long ProVersionNum;

    /**
    * <p>旗舰版主机数</p>
    */
    @SerializedName("FlagshipNum")
    @Expose
    private Long FlagshipNum;

    /**
    * <p>普惠版主机数</p>
    */
    @SerializedName("GeneralNum")
    @Expose
    private Long GeneralNum;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>基础版主机数</p> 
     * @return BasicVersionNum <p>基础版主机数</p>
     */
    public Long getBasicVersionNum() {
        return this.BasicVersionNum;
    }

    /**
     * Set <p>基础版主机数</p>
     * @param BasicVersionNum <p>基础版主机数</p>
     */
    public void setBasicVersionNum(Long BasicVersionNum) {
        this.BasicVersionNum = BasicVersionNum;
    }

    /**
     * Get <p>专业版主机数</p> 
     * @return ProVersionNum <p>专业版主机数</p>
     */
    public Long getProVersionNum() {
        return this.ProVersionNum;
    }

    /**
     * Set <p>专业版主机数</p>
     * @param ProVersionNum <p>专业版主机数</p>
     */
    public void setProVersionNum(Long ProVersionNum) {
        this.ProVersionNum = ProVersionNum;
    }

    /**
     * Get <p>旗舰版主机数</p> 
     * @return FlagshipNum <p>旗舰版主机数</p>
     */
    public Long getFlagshipNum() {
        return this.FlagshipNum;
    }

    /**
     * Set <p>旗舰版主机数</p>
     * @param FlagshipNum <p>旗舰版主机数</p>
     */
    public void setFlagshipNum(Long FlagshipNum) {
        this.FlagshipNum = FlagshipNum;
    }

    /**
     * Get <p>普惠版主机数</p> 
     * @return GeneralNum <p>普惠版主机数</p>
     */
    public Long getGeneralNum() {
        return this.GeneralNum;
    }

    /**
     * Set <p>普惠版主机数</p>
     * @param GeneralNum <p>普惠版主机数</p>
     */
    public void setGeneralNum(Long GeneralNum) {
        this.GeneralNum = GeneralNum;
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

    public DescribeCWPMachineVersionStatisticsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCWPMachineVersionStatisticsResponse(DescribeCWPMachineVersionStatisticsResponse source) {
        if (source.BasicVersionNum != null) {
            this.BasicVersionNum = new Long(source.BasicVersionNum);
        }
        if (source.ProVersionNum != null) {
            this.ProVersionNum = new Long(source.ProVersionNum);
        }
        if (source.FlagshipNum != null) {
            this.FlagshipNum = new Long(source.FlagshipNum);
        }
        if (source.GeneralNum != null) {
            this.GeneralNum = new Long(source.GeneralNum);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BasicVersionNum", this.BasicVersionNum);
        this.setParamSimple(map, prefix + "ProVersionNum", this.ProVersionNum);
        this.setParamSimple(map, prefix + "FlagshipNum", this.FlagshipNum);
        this.setParamSimple(map, prefix + "GeneralNum", this.GeneralNum);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

