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
package com.tencentcloudapi.iss.v20230517.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RecordPlaybackUrl extends AbstractModel {

    /**
    * <p>hls回放url</p>
    */
    @SerializedName("Hls")
    @Expose
    private String Hls;

    /**
    * <p>flv播放地址</p>
    */
    @SerializedName("Flv")
    @Expose
    private String Flv;

    /**
     * Get <p>hls回放url</p> 
     * @return Hls <p>hls回放url</p>
     */
    public String getHls() {
        return this.Hls;
    }

    /**
     * Set <p>hls回放url</p>
     * @param Hls <p>hls回放url</p>
     */
    public void setHls(String Hls) {
        this.Hls = Hls;
    }

    /**
     * Get <p>flv播放地址</p> 
     * @return Flv <p>flv播放地址</p>
     */
    public String getFlv() {
        return this.Flv;
    }

    /**
     * Set <p>flv播放地址</p>
     * @param Flv <p>flv播放地址</p>
     */
    public void setFlv(String Flv) {
        this.Flv = Flv;
    }

    public RecordPlaybackUrl() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RecordPlaybackUrl(RecordPlaybackUrl source) {
        if (source.Hls != null) {
            this.Hls = new String(source.Hls);
        }
        if (source.Flv != null) {
            this.Flv = new String(source.Flv);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Hls", this.Hls);
        this.setParamSimple(map, prefix + "Flv", this.Flv);

    }
}

