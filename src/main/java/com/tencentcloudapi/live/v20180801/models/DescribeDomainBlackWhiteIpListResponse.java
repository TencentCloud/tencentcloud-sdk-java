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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDomainBlackWhiteIpListResponse extends AbstractModel {

    /**
    * 黑白名单标识。
1: 白名单。
2: 黑名单。
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * ip、ip段，逗号分隔。为空标识未配置。
    */
    @SerializedName("Ips")
    @Expose
    private String Ips;

    /**
    * 调度状态：
open 表示打开。
stop 表示关闭。
    */
    @SerializedName("Action")
    @Expose
    private String Action;

    /**
    * 配置状态：
on 表示开启状态。
opening 表示正在开启。
stopping 表示正在关闭。
off 表示关闭状态。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 黑白名单标识。
1: 白名单。
2: 黑名单。 
     * @return Type 黑白名单标识。
1: 白名单。
2: 黑名单。
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set 黑白名单标识。
1: 白名单。
2: 黑名单。
     * @param Type 黑白名单标识。
1: 白名单。
2: 黑名单。
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get ip、ip段，逗号分隔。为空标识未配置。 
     * @return Ips ip、ip段，逗号分隔。为空标识未配置。
     */
    public String getIps() {
        return this.Ips;
    }

    /**
     * Set ip、ip段，逗号分隔。为空标识未配置。
     * @param Ips ip、ip段，逗号分隔。为空标识未配置。
     */
    public void setIps(String Ips) {
        this.Ips = Ips;
    }

    /**
     * Get 调度状态：
open 表示打开。
stop 表示关闭。 
     * @return Action 调度状态：
open 表示打开。
stop 表示关闭。
     */
    public String getAction() {
        return this.Action;
    }

    /**
     * Set 调度状态：
open 表示打开。
stop 表示关闭。
     * @param Action 调度状态：
open 表示打开。
stop 表示关闭。
     */
    public void setAction(String Action) {
        this.Action = Action;
    }

    /**
     * Get 配置状态：
on 表示开启状态。
opening 表示正在开启。
stopping 表示正在关闭。
off 表示关闭状态。 
     * @return Status 配置状态：
on 表示开启状态。
opening 表示正在开启。
stopping 表示正在关闭。
off 表示关闭状态。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 配置状态：
on 表示开启状态。
opening 表示正在开启。
stopping 表示正在关闭。
off 表示关闭状态。
     * @param Status 配置状态：
on 表示开启状态。
opening 表示正在开启。
stopping 表示正在关闭。
off 表示关闭状态。
     */
    public void setStatus(String Status) {
        this.Status = Status;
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

    public DescribeDomainBlackWhiteIpListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDomainBlackWhiteIpListResponse(DescribeDomainBlackWhiteIpListResponse source) {
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Ips != null) {
            this.Ips = new String(source.Ips);
        }
        if (source.Action != null) {
            this.Action = new String(source.Action);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Ips", this.Ips);
        this.setParamSimple(map, prefix + "Action", this.Action);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

