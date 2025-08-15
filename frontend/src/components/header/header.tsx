import type React from "react";
import { HeaderContainer, HeaderLogoImage } from "./style";

const Header: React.FC<{}> = () => {
    return (
        <HeaderContainer>
            <HeaderLogoImage src="public/dev-notes-logo.png" alt="DevNotes logo" />
        </HeaderContainer>
    );
}

export default Header;