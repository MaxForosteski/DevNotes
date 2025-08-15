import type React from "react";
import { useEffect } from "react";
import { useLocation } from "react-router-dom";
import type { props } from "./types";

//Alterar nome do documento de forma dinâmica
const PageTitle:React.FC< props > = ( { title } ) => {
    const location = useLocation();
    
    useEffect(() => {
        document.title = title;
    }, [location, title])

    return null;
}

export default PageTitle;