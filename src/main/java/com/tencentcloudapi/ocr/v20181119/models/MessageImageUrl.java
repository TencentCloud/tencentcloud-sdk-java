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

public class MessageImageUrl extends AbstractModel {

    /**
    * <p>图片 URL 或 Base64 Data URI。</p><p>- HTTP(S) URL：如 https://host/path/image.jpg，不允许内网地址；</p><p>- Base64 Data URI：如 data:image/png;base64,iVBORw0KGgo...；</p><p>- 支持格式：PNG、JPG、JPEG、BMP、WEBP、TIFF；</p><p>- 文件大小：≤ 10 MB；</p><p>- 单边分辨率：20 ~ 10000 px；</p><p>- 单次请求图片数：≤ 1 张。</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
     * Get <p>图片 URL 或 Base64 Data URI。</p><p>- HTTP(S) URL：如 https://host/path/image.jpg，不允许内网地址；</p><p>- Base64 Data URI：如 data:image/png;base64,iVBORw0KGgo...；</p><p>- 支持格式：PNG、JPG、JPEG、BMP、WEBP、TIFF；</p><p>- 文件大小：≤ 10 MB；</p><p>- 单边分辨率：20 ~ 10000 px；</p><p>- 单次请求图片数：≤ 1 张。</p> 
     * @return Url <p>图片 URL 或 Base64 Data URI。</p><p>- HTTP(S) URL：如 https://host/path/image.jpg，不允许内网地址；</p><p>- Base64 Data URI：如 data:image/png;base64,iVBORw0KGgo...；</p><p>- 支持格式：PNG、JPG、JPEG、BMP、WEBP、TIFF；</p><p>- 文件大小：≤ 10 MB；</p><p>- 单边分辨率：20 ~ 10000 px；</p><p>- 单次请求图片数：≤ 1 张。</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>图片 URL 或 Base64 Data URI。</p><p>- HTTP(S) URL：如 https://host/path/image.jpg，不允许内网地址；</p><p>- Base64 Data URI：如 data:image/png;base64,iVBORw0KGgo...；</p><p>- 支持格式：PNG、JPG、JPEG、BMP、WEBP、TIFF；</p><p>- 文件大小：≤ 10 MB；</p><p>- 单边分辨率：20 ~ 10000 px；</p><p>- 单次请求图片数：≤ 1 张。</p>
     * @param Url <p>图片 URL 或 Base64 Data URI。</p><p>- HTTP(S) URL：如 https://host/path/image.jpg，不允许内网地址；</p><p>- Base64 Data URI：如 data:image/png;base64,iVBORw0KGgo...；</p><p>- 支持格式：PNG、JPG、JPEG、BMP、WEBP、TIFF；</p><p>- 文件大小：≤ 10 MB；</p><p>- 单边分辨率：20 ~ 10000 px；</p><p>- 单次请求图片数：≤ 1 张。</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    public MessageImageUrl() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MessageImageUrl(MessageImageUrl source) {
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Url", this.Url);

    }
}

